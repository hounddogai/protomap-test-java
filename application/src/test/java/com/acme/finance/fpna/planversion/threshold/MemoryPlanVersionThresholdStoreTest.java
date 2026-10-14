package com.acme.finance.fpna.planversion.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPlanVersionThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        PlanVersionThresholdStore store = PlanVersionThresholdStores.newMemoryPlanVersionThresholdStore();
        PlanVersionThreshold item = PlanVersionThresholds.newPlanVersionThreshold("code-309", "name-295");
        store.save(item);
        PlanVersionThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
