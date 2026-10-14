package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedPerformanceObligationTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedPerformanceObligationTargetStore store = BatchedPerformanceObligationTargetStores.newMemoryBatchedPerformanceObligationTargetStore();
        BatchedPerformanceObligationTarget item = BatchedPerformanceObligationTargets.newBatchedPerformanceObligationTarget("code-478", "label-718");
        store.save(item);
        BatchedPerformanceObligationTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
