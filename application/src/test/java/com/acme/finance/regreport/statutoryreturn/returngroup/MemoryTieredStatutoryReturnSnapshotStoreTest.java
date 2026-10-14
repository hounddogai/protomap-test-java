package com.acme.finance.regreport.statutoryreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredStatutoryReturnSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredStatutoryReturnSnapshotStore store = TieredStatutoryReturnSnapshotStores.newMemoryTieredStatutoryReturnSnapshotStore();
        TieredStatutoryReturnSnapshot item = TieredStatutoryReturnSnapshots.newTieredStatutoryReturnSnapshot("code-718", "title-187");
        store.save(item);
        TieredStatutoryReturnSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
