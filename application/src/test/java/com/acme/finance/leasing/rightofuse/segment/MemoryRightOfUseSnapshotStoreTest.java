package com.acme.finance.leasing.rightofuse.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUseSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUseSnapshotStore store = RightOfUseSnapshotStores.newMemoryRightOfUseSnapshotStore();
        RightOfUseSnapshot item = RightOfUseSnapshots.newRightOfUseSnapshot("code-168", "name-709");
        store.save(item);
        RightOfUseSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
