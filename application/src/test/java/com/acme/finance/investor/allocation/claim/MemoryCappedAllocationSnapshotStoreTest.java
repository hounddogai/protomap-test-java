package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedAllocationSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedAllocationSnapshotStore store = CappedAllocationSnapshotStores.newMemoryCappedAllocationSnapshotStore();
        CappedAllocationSnapshot item = CappedAllocationSnapshots.newCappedAllocationSnapshot("code-918", "title-880");
        store.save(item);
        CappedAllocationSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
