package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackCapitalCallScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackCapitalCallScoreStore store = FallbackCapitalCallScoreStores.newMemoryFallbackCapitalCallScoreStore();
        FallbackCapitalCallScore item = FallbackCapitalCallScores.newFallbackCapitalCallScore("code-834", "label-94");
        store.save(item);
        FallbackCapitalCallScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
