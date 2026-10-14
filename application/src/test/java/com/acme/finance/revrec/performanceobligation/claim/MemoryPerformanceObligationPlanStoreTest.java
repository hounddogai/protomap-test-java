package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPerformanceObligationPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        PerformanceObligationPlanStore store = PerformanceObligationPlanStores.newMemoryPerformanceObligationPlanStore();
        PerformanceObligationPlan item = PerformanceObligationPlans.newPerformanceObligationPlan("code-514", "label-614");
        store.save(item);
        PerformanceObligationPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
