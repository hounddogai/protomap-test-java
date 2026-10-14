package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedAllocationGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedAllocationGroupStore store = BatchedAllocationGroupStores.newMemoryBatchedAllocationGroupStore();
        BatchedAllocationGroup item = BatchedAllocationGroups.newBatchedAllocationGroup("code-900", "label-492");
        store.save(item);
        BatchedAllocationGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
