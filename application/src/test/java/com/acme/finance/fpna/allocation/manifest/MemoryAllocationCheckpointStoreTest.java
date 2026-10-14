package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationCheckpointStore store = AllocationCheckpointStores.newMemoryAllocationCheckpointStore();
        AllocationCheckpoint item = AllocationCheckpoints.newAllocationCheckpoint("code-193", "title-587");
        store.save(item);
        AllocationCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
