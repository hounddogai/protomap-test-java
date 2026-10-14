package com.acme.finance.closeops.periodclose.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptivePeriodCloseEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptivePeriodCloseEstimateStore store = AdaptivePeriodCloseEstimateStores.newMemoryAdaptivePeriodCloseEstimateStore();
        AdaptivePeriodCloseEstimate item = AdaptivePeriodCloseEstimates.newAdaptivePeriodCloseEstimate("code-695", "label-920");
        store.save(item);
        AdaptivePeriodCloseEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
