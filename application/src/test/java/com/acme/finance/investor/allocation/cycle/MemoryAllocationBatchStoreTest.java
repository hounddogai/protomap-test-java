package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationBatchStore store = AllocationBatchStores.newMemoryAllocationBatchStore();
        AllocationBatch item = AllocationBatches.newAllocationBatch("code-257", "name-824");
        store.save(item);
        AllocationBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
