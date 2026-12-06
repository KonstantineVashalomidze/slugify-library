import com.github.konstantinevashalomidze.slugify.Slugifier;
import com.github.konstantinevashalomidze.slugify.SlugifyInputException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SlugifierTest {

    private final Locale DEFAULT_LOCALE = Locale.getDefault();
    @AfterEach
    void tearDown() {
        Locale.setDefault(DEFAULT_LOCALE);
    }


    @Test
    void lowercasesAndJoinsWordsWithDash() {
        Slugifier slugifier = Slugifier.withNoTransliterator();
        String actual = slugifier.slugify("Hello, World!");
        String expected = "hello-world";

        assertEquals(expected, actual);
    }

    @Test
    void throwsOnNullInput() {
        Slugifier slugifier = Slugifier.withNoTransliterator();

        SlugifyInputException ex = assertThrows(SlugifyInputException.class,
                () -> slugifier.slugify(null));

        assertEquals("Input cannot be null", ex.getMessage());
    }

    @Test
    void lowercasesTransliteratesAndJoinsWithDash() {
        Slugifier slugifier = Slugifier.withGeorgianTransliterator();

        String actual = slugifier.slugify("გამარჯობა, World!");
        String expected = "gamarjoba-world";

        assertEquals(expected, actual);
    }


    @Test
    void expandsGeorgianLetterIntoTwoCharacters() {
        Slugifier slugifier = Slugifier.withGeorgianTransliterator();

        String actual = slugifier.slugify("ჟურნალი");
        String expected = "zhurnali";

        assertEquals(expected, actual);
    }

    @Test
    void differentGeorgianLettersTurnIntoSameCharacters() {
        Slugifier slugifier = Slugifier.withGeorgianTransliterator();

        String actual = slugifier.slugify("პარიზი ფარიზი");
        String expected = "parizi-parizi";

        assertEquals(expected, actual);
    }

    @Test
    void defaultSlugifierHasNoGeorgianKnowledge() {
        Slugifier slugifier = Slugifier.withNoTransliterator();

        String actual = slugifier.slugify("გამარჯობა");
        String expected = "";

        assertEquals(expected, actual);
    }

    @Test
    void unknownCharacterInTheMiddleOfTheWordBecomesSeparator() {
        Slugifier slugifier = Slugifier.withNoTransliterator();

        String actual = slugifier.slugify("abПcd");
        String expected = "ab-cd";

        assertEquals(expected, actual);
    }

    @Test
    void trimsAndCollapsesWhitespaces() {
        Slugifier slugifier = Slugifier.withNoTransliterator();

        String actual = slugifier.slugify("  a    b  ");
        String expected = "a-b";

        assertEquals(expected, actual);
    }

    @Test
    void collapsesSpecialCharacters() {
        Slugifier slugifier = Slugifier.withNoTransliterator();

        String actual = slugifier.slugify("!!!");
        String expected = "";

        assertEquals(expected, actual);
    }

    @Test
    void emptySlugBecomesEmpty() {
        Slugifier slugifier = Slugifier.withNoTransliterator();

        String actual = slugifier.slugify("");
        String expected = "";

        assertEquals(expected, actual);
    }

    @Test
    void localeHasNoEffect() {
        Slugifier slugifier = Slugifier.withNoTransliterator();

        Locale.setDefault(Locale.forLanguageTag("tr"));

        String actual = slugifier.slugify("TITLE");
        String expected = "title";

        assertEquals(expected, actual);

    }

    @Test
    void lettersWithAccentsAreFilteredOut() {
        Slugifier slugifier = Slugifier.withNoTransliterator();

        String actual = slugifier.slugify("Café");
        String expected = "caf";

        assertEquals(expected, actual);
    }

}
