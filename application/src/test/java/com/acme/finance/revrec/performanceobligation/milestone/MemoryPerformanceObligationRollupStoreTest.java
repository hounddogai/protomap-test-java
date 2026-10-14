package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPerformanceObligationRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        PerformanceObligationRollupStore store = PerformanceObligationRollupStores.newMemoryPerformanceObligationRollupStore();
        PerformanceObligationRollup item = PerformanceObligationRollups.newPerformanceObligationRollup("code-529", "title-427");
        store.save(item);
        PerformanceObligationRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
