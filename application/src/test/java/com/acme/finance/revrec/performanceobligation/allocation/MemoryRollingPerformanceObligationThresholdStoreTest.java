package com.acme.finance.revrec.performanceobligation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingPerformanceObligationThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingPerformanceObligationThresholdStore store = RollingPerformanceObligationThresholdStores.newMemoryRollingPerformanceObligationThresholdStore();
        RollingPerformanceObligationThreshold item = RollingPerformanceObligationThresholds.newRollingPerformanceObligationThreshold("code-721", "label-15");
        store.save(item);
        RollingPerformanceObligationThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
