package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalPerformanceObligationWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalPerformanceObligationWindowStore store = GlobalPerformanceObligationWindowStores.newMemoryGlobalPerformanceObligationWindowStore();
        GlobalPerformanceObligationWindow item = GlobalPerformanceObligationWindows.newGlobalPerformanceObligationWindow("code-357", "name-2");
        store.save(item);
        GlobalPerformanceObligationWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
