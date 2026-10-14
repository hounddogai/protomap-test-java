package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveConsolidationEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveConsolidationEstimateStore store = AdaptiveConsolidationEstimateStores.newMemoryAdaptiveConsolidationEstimateStore();
        AdaptiveConsolidationEstimate item = AdaptiveConsolidationEstimates.newAdaptiveConsolidationEstimate("code-561", "title-303");
        store.save(item);
        AdaptiveConsolidationEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
