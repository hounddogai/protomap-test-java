package com.acme.finance.closeops.periodclose.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodCloseEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodCloseEstimateStore store = PeriodCloseEstimateStores.newMemoryPeriodCloseEstimateStore();
        PeriodCloseEstimate item = PeriodCloseEstimates.newPeriodCloseEstimate("code-239", "title-32");
        store.save(item);
        PeriodCloseEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
