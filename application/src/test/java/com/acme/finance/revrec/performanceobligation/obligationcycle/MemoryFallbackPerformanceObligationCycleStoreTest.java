package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackPerformanceObligationCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackPerformanceObligationCycleStore store = FallbackPerformanceObligationCycleStores.newMemoryFallbackPerformanceObligationCycleStore();
        FallbackPerformanceObligationCycle item = FallbackPerformanceObligationCycles.newFallbackPerformanceObligationCycle("code-399", "title-762");
        store.save(item);
        FallbackPerformanceObligationCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
