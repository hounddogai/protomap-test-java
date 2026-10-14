package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredPerformanceObligationExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredPerformanceObligationExceptionStore store = TieredPerformanceObligationExceptionStores.newMemoryTieredPerformanceObligationExceptionStore();
        TieredPerformanceObligationException item = TieredPerformanceObligationExceptions.newTieredPerformanceObligationException("code-586", "name-891");
        store.save(item);
        TieredPerformanceObligationException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
