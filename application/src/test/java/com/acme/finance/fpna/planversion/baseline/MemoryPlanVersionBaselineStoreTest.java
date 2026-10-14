package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPlanVersionBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        PlanVersionBaselineStore store = PlanVersionBaselineStores.newMemoryPlanVersionBaselineStore();
        PlanVersionBaseline item = PlanVersionBaselines.newPlanVersionBaseline("code-224", "label-309");
        store.save(item);
        PlanVersionBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
