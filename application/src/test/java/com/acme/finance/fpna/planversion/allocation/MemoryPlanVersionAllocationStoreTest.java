package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPlanVersionAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        PlanVersionAllocationStore store = PlanVersionAllocationStores.newMemoryPlanVersionAllocationStore();
        PlanVersionAllocation item = PlanVersionAllocations.newPlanVersionAllocation("code-631", "name-412");
        store.save(item);
        PlanVersionAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
