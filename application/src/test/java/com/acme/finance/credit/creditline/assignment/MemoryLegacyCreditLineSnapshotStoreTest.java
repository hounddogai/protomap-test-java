package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyCreditLineSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyCreditLineSnapshotStore store = LegacyCreditLineSnapshotStores.newMemoryLegacyCreditLineSnapshotStore();
        LegacyCreditLineSnapshot item = LegacyCreditLineSnapshots.newLegacyCreditLineSnapshot("code-838", "label-138");
        store.save(item);
        LegacyCreditLineSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
