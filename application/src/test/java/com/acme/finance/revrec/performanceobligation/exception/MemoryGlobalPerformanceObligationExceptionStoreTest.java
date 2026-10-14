package com.acme.finance.revrec.performanceobligation.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalPerformanceObligationExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalPerformanceObligationExceptionStore store = GlobalPerformanceObligationExceptionStores.newMemoryGlobalPerformanceObligationExceptionStore();
        GlobalPerformanceObligationException item = GlobalPerformanceObligationExceptions.newGlobalPerformanceObligationException("code-370", "name-131");
        store.save(item);
        GlobalPerformanceObligationException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
