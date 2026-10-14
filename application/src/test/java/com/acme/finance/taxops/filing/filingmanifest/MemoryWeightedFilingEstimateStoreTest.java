package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedFilingEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedFilingEstimateStore store = WeightedFilingEstimateStores.newMemoryWeightedFilingEstimateStore();
        WeightedFilingEstimate item = WeightedFilingEstimates.newWeightedFilingEstimate("code-266", "title-57");
        store.save(item);
        WeightedFilingEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
