package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryRightOfUseSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryRightOfUseSnapshotStore store = PrimaryRightOfUseSnapshotStores.newMemoryPrimaryRightOfUseSnapshotStore();
        PrimaryRightOfUseSnapshot item = PrimaryRightOfUseSnapshots.newPrimaryRightOfUseSnapshot("code-186", "name-333");
        store.save(item);
        PrimaryRightOfUseSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
