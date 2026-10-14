package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedEliminationVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedEliminationVarianceStore store = WeightedEliminationVarianceStores.newMemoryWeightedEliminationVarianceStore();
        WeightedEliminationVariance item = WeightedEliminationVariances.newWeightedEliminationVariance("code-477", "label-462");
        store.save(item);
        WeightedEliminationVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
