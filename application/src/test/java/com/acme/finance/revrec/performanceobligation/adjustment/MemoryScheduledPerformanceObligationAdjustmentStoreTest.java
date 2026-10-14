package com.acme.finance.revrec.performanceobligation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledPerformanceObligationAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledPerformanceObligationAdjustmentStore store = ScheduledPerformanceObligationAdjustmentStores.newMemoryScheduledPerformanceObligationAdjustmentStore();
        ScheduledPerformanceObligationAdjustment item = ScheduledPerformanceObligationAdjustments.newScheduledPerformanceObligationAdjustment(
                "code-583",
                "name-246");
        store.save(item);
        ScheduledPerformanceObligationAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
