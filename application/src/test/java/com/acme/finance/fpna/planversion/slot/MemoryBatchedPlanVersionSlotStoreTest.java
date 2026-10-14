package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedPlanVersionSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedPlanVersionSlotStore store = BatchedPlanVersionSlotStores.newMemoryBatchedPlanVersionSlotStore();
        BatchedPlanVersionSlot item = BatchedPlanVersionSlots.newBatchedPlanVersionSlot("code-899", "name-172");
        store.save(item);
        BatchedPlanVersionSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
