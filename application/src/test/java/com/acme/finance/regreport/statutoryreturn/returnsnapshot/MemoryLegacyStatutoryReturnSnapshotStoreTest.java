package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyStatutoryReturnSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyStatutoryReturnSnapshotStore store = LegacyStatutoryReturnSnapshotStores.newMemoryLegacyStatutoryReturnSnapshotStore();
        LegacyStatutoryReturnSnapshot item = LegacyStatutoryReturnSnapshots.newLegacyStatutoryReturnSnapshot("code-449", "label-970");
        store.save(item);
        LegacyStatutoryReturnSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
