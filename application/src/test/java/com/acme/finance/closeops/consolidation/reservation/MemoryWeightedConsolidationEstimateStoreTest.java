package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedConsolidationEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedConsolidationEstimateStore store = WeightedConsolidationEstimateStores.newMemoryWeightedConsolidationEstimateStore();
        WeightedConsolidationEstimate item = WeightedConsolidationEstimates.newWeightedConsolidationEstimate("code-284", "label-548");
        store.save(item);
        WeightedConsolidationEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
