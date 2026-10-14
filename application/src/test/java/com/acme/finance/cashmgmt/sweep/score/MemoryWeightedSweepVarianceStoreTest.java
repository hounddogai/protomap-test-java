package com.acme.finance.cashmgmt.sweep.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedSweepVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedSweepVarianceStore store = WeightedSweepVarianceStores.newMemoryWeightedSweepVarianceStore();
        WeightedSweepVariance item = WeightedSweepVariances.newWeightedSweepVariance("code-911", "title-729");
        store.save(item);
        WeightedSweepVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
