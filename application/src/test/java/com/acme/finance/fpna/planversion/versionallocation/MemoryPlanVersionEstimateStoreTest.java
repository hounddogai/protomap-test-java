package com.acme.finance.fpna.planversion.versionallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPlanVersionEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        PlanVersionEstimateStore store = PlanVersionEstimateStores.newMemoryPlanVersionEstimateStore();
        PlanVersionEstimate item = PlanVersionEstimates.newPlanVersionEstimate("code-154", "label-465");
        store.save(item);
        PlanVersionEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
