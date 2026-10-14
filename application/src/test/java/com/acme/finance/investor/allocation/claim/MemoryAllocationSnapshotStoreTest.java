package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationSnapshotStore store = AllocationSnapshotStores.newMemoryAllocationSnapshotStore();
        AllocationSnapshot item = AllocationSnapshots.newAllocationSnapshot("code-755", "label-315");
        store.save(item);
        AllocationSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
