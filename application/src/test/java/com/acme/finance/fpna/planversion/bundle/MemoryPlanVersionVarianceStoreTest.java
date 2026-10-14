package com.acme.finance.fpna.planversion.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPlanVersionVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        PlanVersionVarianceStore store = PlanVersionVarianceStores.newMemoryPlanVersionVarianceStore();
        PlanVersionVariance item = PlanVersionVariances.newPlanVersionVariance("code-459", "title-129");
        store.save(item);
        PlanVersionVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
