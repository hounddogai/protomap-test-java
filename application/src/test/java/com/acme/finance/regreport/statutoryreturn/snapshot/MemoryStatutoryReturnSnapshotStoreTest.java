package com.acme.finance.regreport.statutoryreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStatutoryReturnSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        StatutoryReturnSnapshotStore store = StatutoryReturnSnapshotStores.newMemoryStatutoryReturnSnapshotStore();
        StatutoryReturnSnapshot item = StatutoryReturnSnapshots.newStatutoryReturnSnapshot("code-634", "label-949");
        store.save(item);
        StatutoryReturnSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
