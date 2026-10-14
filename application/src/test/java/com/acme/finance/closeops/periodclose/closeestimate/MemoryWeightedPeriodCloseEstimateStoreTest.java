package com.acme.finance.closeops.periodclose.closeestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedPeriodCloseEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedPeriodCloseEstimateStore store = WeightedPeriodCloseEstimateStores.newMemoryWeightedPeriodCloseEstimateStore();
        WeightedPeriodCloseEstimate item = WeightedPeriodCloseEstimates.newWeightedPeriodCloseEstimate("code-818", "title-804");
        store.save(item);
        WeightedPeriodCloseEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
