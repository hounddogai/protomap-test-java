package com.acme.finance.revrec.performanceobligation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedPerformanceObligationExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedPerformanceObligationExceptionStore store = BatchedPerformanceObligationExceptionStores.newMemoryBatchedPerformanceObligationExceptionStore();
        BatchedPerformanceObligationException item = BatchedPerformanceObligationExceptions.newBatchedPerformanceObligationException("code-724", "name-84");
        store.save(item);
        BatchedPerformanceObligationException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
