package com.acme.finance.regreport.filing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalFilingSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalFilingSnapshotStore store = GlobalFilingSnapshotStores.newMemoryGlobalFilingSnapshotStore();
        GlobalFilingSnapshot item = GlobalFilingSnapshots.newGlobalFilingSnapshot("code-106", "title-173");
        store.save(item);
        GlobalFilingSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
