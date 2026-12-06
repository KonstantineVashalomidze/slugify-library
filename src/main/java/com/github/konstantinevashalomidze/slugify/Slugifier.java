package com.github.konstantinevashalomidze.slugify;

import java.util.List;
import java.util.Locale;
import java.util.function.UnaryOperator;

/**
 * @author Konstantine Vashalomidze
 */
public final class Slugifier {
    private final List<UnaryOperator<String>> pipe;
    private static List<UnaryOperator<String>> initPipe(Transliterator transliterator) {
        return List.of(
                // Transliterate
                transliterator::transliterate,
                // Remove non-ascii
                input -> {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < input.length(); i++) {
                        char c = input.charAt(i);
                        if (isLetterOrDigit(c)) {
                            sb.append(c);
                        } else {
                            sb.append("-");
                        }
                    }
                    return sb.toString();
                },
                // Collapse
                input -> {
                    StringBuilder sb = new StringBuilder();
                    boolean prevIsDash = false;
                    for (int i = 0; i < input.length(); i++) {
                        char c = input.charAt(i);
                        if (isLetterOrDigit(c)) {
                            sb.append(c);
                            prevIsDash = false;
                        } else {
                            if (!prevIsDash) {
                                sb.append("-");
                                prevIsDash = true;
                            }
                        }
                    }
                    return sb.toString();
                },
                // Remove prefix or postfix dashes if any
                input -> {
                    StringBuilder sb = new StringBuilder(input);
                    if (!sb.isEmpty() && sb.charAt(0) == '-') {
                        sb.deleteCharAt(0);
                    }

                    if (!sb.isEmpty() && sb.charAt(sb.length() - 1) == '-') {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                },
                // Lowercase
                input -> input.toLowerCase(Locale.ROOT)
        );
    }

    private Slugifier(Transliterator transliterator) {
        pipe = initPipe(transliterator);
    }

    /**
     * Turns a string into a URL-safe slug.
     * <p>
     * Georgian letters are transliterated only if this instance was created with
     * {@link #withGeorgianTransliterator()}. After that, any character outside
     * {@code A-Z}, {@code a-z} and {@code 0-9} (spaces, punctuation, emoji, unsupported
     * letters) is a separator. Each run of separators becomes a single {@code -}, and no
     * {@code -} appears at the start or end.
     *
     * @param input any string
     * @return the slug, containing only lowercase {@code a-z}, {@code 0-9} and single
     *         {@code -}; an empty string if nothing usable is left
     * @throws SlugifyInputException if {@code input} is null
     */
    public String slugify(String input) {
        if (input == null) {
            throw new SlugifyInputException("Input cannot be null");
        }
        String slugified = input;
        for (var p : pipe) {
            slugified = p.apply(slugified);
        }
        return slugified;
    }

    private static boolean isLetterOrDigit(char c) {
        return c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z' || c >= '0' && c <= '9';
    }

    /* static factory methods */

    /**
     * Creates a slugifier that does no transliteration. This is the right choice for
     * English and other ASCII text.
     * <p>
     * Non-ASCII letters are treated as separators, so {@code "გამარჯობა"} gives an
     * empty string and {@code "Café"} gives {@code "caf"}.
     *
     * @return a slugifier without transliteration
     */
    public static Slugifier withNoTransliterator() {
        return new Slugifier(input -> input);
    }

    /**
     * Creates a slugifier that transliterates Georgian letters to ASCII, for example
     * {@code "გამარჯობა World"} gives {@code "gamarjoba-world"}.
     * <p>
     * Different Georgian letters can give the same output: {@code პ} and {@code ფ} both
     * become {@code p}, and {@code კ} and {@code ქ} both become {@code k}.
     *
     * @return a slugifier with Georgian transliteration
     */
    public static Slugifier withGeorgianTransliterator() {
        return new Slugifier(new GeorgianTransliterator());
    }

}