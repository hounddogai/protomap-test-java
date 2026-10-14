package com.acme.finance.closeops.periodclose.closeestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalPeriodCloseBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalPeriodCloseBatchStore store = SeasonalPeriodCloseBatchStores.newMemorySeasonalPeriodCloseBatchStore();
        SeasonalPeriodCloseBatch item = SeasonalPeriodCloseBatches.newSeasonalPeriodCloseBatch("code-238", "title-742");
        store.save(item);
        SeasonalPeriodCloseBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
