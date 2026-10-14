package com.acme.finance.fpna.planversion.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPlanVersionAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        PlanVersionAssignmentStore store = PlanVersionAssignmentStores.newMemoryPlanVersionAssignmentStore();
        PlanVersionAssignment item = PlanVersionAssignments.newPlanVersionAssignment("code-112", "label-45");
        store.save(item);
        PlanVersionAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
