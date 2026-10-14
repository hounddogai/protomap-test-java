package com.acme.finance.revrec.performanceobligation.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPerformanceObligationAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        PerformanceObligationAdjustmentStore store = PerformanceObligationAdjustmentStores.newMemoryPerformanceObligationAdjustmentStore();
        PerformanceObligationAdjustment item = PerformanceObligationAdjustments.newPerformanceObligationAdjustment("code-957", "label-629");
        store.save(item);
        PerformanceObligationAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
