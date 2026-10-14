package com.acme.finance.fpna.planversion.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPlanVersionSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        PlanVersionSlotStore store = PlanVersionSlotStores.newMemoryPlanVersionSlotStore();
        PlanVersionSlot item = PlanVersionSlots.newPlanVersionSlot("code-582", "label-362");
        store.save(item);
        PlanVersionSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
