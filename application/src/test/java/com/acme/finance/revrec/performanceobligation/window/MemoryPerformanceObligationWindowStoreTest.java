package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPerformanceObligationWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        PerformanceObligationWindowStore store = PerformanceObligationWindowStores.newMemoryPerformanceObligationWindowStore();
        PerformanceObligationWindow item = PerformanceObligationWindows.newPerformanceObligationWindow("code-35", "name-520");
        store.save(item);
        PerformanceObligationWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
