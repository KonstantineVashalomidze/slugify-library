# slugify

A lightweight Java library that turns any text into URL-safe slugs,
with built-in transliteration for Georgian.


## Features

* Produces slugs containing only lowercase `a-z`, `0-9` and single `-`
* Collapses runs of spaces, punctuation and other characters into one `-`
* Trims `-` from the start and end
* Supports Georgian transliteration, `გამარჯობა` becomes `gamarjoba`
* Supports choosing the script through named factory methods
* Fails fast with `SlugifyInputException` on `null` input
* Returns an empty string if nothing usable is left
* Locale independent, the result is the same on every machine

## Installation

Installation via JitPack:

[![](https://jitpack.io/v/KonstantineVashalomidze/slugify-library.svg)](https://jitpack.io/#KonstantineVashalomidze/slugify-library)

## Quickstart

```java
import com.github.konstantinevashalomidze.slugify.Slugifier;

public class Main {
    public static void main(String... args) {
        Slugifier english = Slugifier.withNoTransliterator();
        String a = english.slugify("Hello, World!");        // hello-world

        Slugifier georgian = Slugifier.withGeorgianTransliterator();
        String b = georgian.slugify("გამარჯობა, World!");   // gamarjoba-world
    }
}
```

## API Reference

### Creating a slugifier

```java
Slugifier plain = Slugifier.withNoTransliterator();          // english and other ASCII text
Slugifier georgian = Slugifier.withGeorgianTransliterator(); // georgian letters become ASCII
```

### Slugifying text

```java
String slug = georgian.slugify("ჟურნალი");   // zhurnali
String empty = plain.slugify("!!!");          // empty string, never null
String same = plain.slugify("  a   b  ");     // a-b
plain.slugify(null);                          // throws SlugifyInputException
```

### Separators

```
Hello, World!       -> hello-world
hello😀world        -> hello-world
გამარჯობა           -> empty string with withNoTransliterator()
abПcd               -> ab-cd with withGeorgianTransliterator()
```

Any character outside `A-Z`, `a-z` and `0-9` is a separator after transliteration. Each run of separators becomes a single `-`.

## License

MIT - see [LICENSE](LICENSE) for details.