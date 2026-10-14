package com.acme.finance.fpna.allocation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationPlanStore store = AllocationPlanStores.newMemoryAllocationPlanStore();
        AllocationPlan item = AllocationPlans.newAllocationPlan("code-43", "label-58");
        store.save(item);
        AllocationPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
