package com.acme.finance.closeops.periodclose.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptivePeriodCloseScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptivePeriodCloseScoreStore store = AdaptivePeriodCloseScoreStores.newMemoryAdaptivePeriodCloseScoreStore();
        AdaptivePeriodCloseScore item = AdaptivePeriodCloseScores.newAdaptivePeriodCloseScore("code-592", "name-535");
        store.save(item);
        AdaptivePeriodCloseScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
