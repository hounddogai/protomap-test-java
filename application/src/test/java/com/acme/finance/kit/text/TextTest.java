package com.acme.finance.kit.text;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class TextTest {
    @Test
    void normalizesCaseAndSpace() {
        assertEquals("mixed case", Text.normalize("  Mixed Case "), "normalizes case and space");
    }

    @Test
    void slugifiesNames() {
        assertEquals("spring-sale-2026", Text.slugify(" Spring  Sale 2026 "), "slugifies names");
    }

    @Test
    void truncatesLongValues() {
        assertEquals("abc...", Text.truncate("abcdefghij", 6), "truncates long values");
    }

    @Test
    void keepsShortValues() {
        assertEquals("abc", Text.truncate("abc", 6), "keeps short values");
    }

    @Test
    void masksAllButTheTail() {
        assertEquals("************1111", Text.maskTail("4111111111111111", 4), "masks all but the tail");
    }

    @Test
    void countsWords() {
        assertEquals(3, Text.wordCount("  one two  three "), "counts words");
    }

    @Test
    void fitsToAWidth() {
        assertEquals("ab  ", Text.fit("ab", 4), "fits to a width");
    }

    @Test
    void joinsOnlyNonEmptyParts() {
        assertEquals("a/b", Text.joinNonEmpty(new ArrayList<>(List.of("a", " ", "b")), "/"), "joined");
        assertTrue(Text.containsAny("Late Fee", new ArrayList<>(List.of("fee"))), "contains fee");
    }
}
