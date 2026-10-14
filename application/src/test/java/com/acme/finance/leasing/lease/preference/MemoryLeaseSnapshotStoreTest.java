package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseSnapshotStore store = LeaseSnapshotStores.newMemoryLeaseSnapshotStore();
        LeaseSnapshot item = LeaseSnapshots.newLeaseSnapshot("code-6", "name-215");
        store.save(item);
        LeaseSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
