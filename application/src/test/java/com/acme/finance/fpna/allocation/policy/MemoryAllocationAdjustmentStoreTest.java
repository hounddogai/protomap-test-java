package com.acme.finance.fpna.allocation.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationAdjustmentStore store = AllocationAdjustmentStores.newMemoryAllocationAdjustmentStore();
        AllocationAdjustment item = AllocationAdjustments.newAllocationAdjustment("code-979", "name-184");
        store.save(item);
        AllocationAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
