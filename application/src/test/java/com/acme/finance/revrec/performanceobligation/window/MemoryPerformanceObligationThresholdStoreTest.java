package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPerformanceObligationThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        PerformanceObligationThresholdStore store = PerformanceObligationThresholdStores.newMemoryPerformanceObligationThresholdStore();
        PerformanceObligationThreshold item = PerformanceObligationThresholds.newPerformanceObligationThreshold("code-886", "label-599");
        store.save(item);
        PerformanceObligationThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
