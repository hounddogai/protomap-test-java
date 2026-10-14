package com.acme.finance.cashmgmt.cashposition.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientCashPositionScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientCashPositionScoreStore store = LenientCashPositionScoreStores.newMemoryLenientCashPositionScoreStore();
        LenientCashPositionScore item = LenientCashPositionScores.newLenientCashPositionScore("code-204", "title-465");
        store.save(item);
        LenientCashPositionScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
