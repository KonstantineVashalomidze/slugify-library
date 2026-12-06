package com.github.konstantinevashalomidze.slugify;


import java.util.HashMap;
import java.util.Map;

/**
 * @author Konstantine Vashalomidze
 */
final class GeorgianTransliterator implements Transliterator {
    private final Map<Character, String> transliterationTable =  new HashMap<>();

    {
        transliterationTable.put('ა', "a");
        transliterationTable.put('ბ', "b");
        transliterationTable.put('გ', "g");
        transliterationTable.put('დ', "d");
        transliterationTable.put('ე', "e");
        transliterationTable.put('ვ', "v");
        transliterationTable.put('ზ', "z");
        transliterationTable.put('თ', "t");
        transliterationTable.put('ი', "i");
        transliterationTable.put('კ', "k");
        transliterationTable.put('ლ', "l");
        transliterationTable.put('მ', "m");
        transliterationTable.put('ნ', "n");
        transliterationTable.put('ო', "o");
        transliterationTable.put('პ', "p");
        transliterationTable.put('ჟ', "zh");
        transliterationTable.put('რ', "r");
        transliterationTable.put('ს', "s");
        transliterationTable.put('ტ', "t");
        transliterationTable.put('უ', "u");
        transliterationTable.put('ფ', "p");
        transliterationTable.put('ქ', "k");
        transliterationTable.put('ღ', "gh");
        transliterationTable.put('ყ', "q");
        transliterationTable.put('შ', "sh");
        transliterationTable.put('ჩ', "ch");
        transliterationTable.put('ც', "ts");
        transliterationTable.put('ძ', "dz");
        transliterationTable.put('წ', "ts");
        transliterationTable.put('ჭ', "ch");
        transliterationTable.put('ხ', "kh");
        transliterationTable.put('ჯ', "j");
        transliterationTable.put('ჰ', "h");
    }

    GeorgianTransliterator() {}

    @Override
    public String transliterate(String input) {
        StringBuilder sb = new StringBuilder();
        for (char c : input.toCharArray()) {
            if (transliterationTable.containsKey(c)) {
                sb.append(transliterationTable.get(c));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}