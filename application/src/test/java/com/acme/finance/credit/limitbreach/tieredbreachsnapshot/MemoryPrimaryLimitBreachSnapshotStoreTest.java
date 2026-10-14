package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryLimitBreachSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryLimitBreachSnapshotStore store = PrimaryLimitBreachSnapshotStores.newMemoryPrimaryLimitBreachSnapshotStore();
        PrimaryLimitBreachSnapshot item = PrimaryLimitBreachSnapshots.newPrimaryLimitBreachSnapshot("code-237", "label-996");
        store.save(item);
        PrimaryLimitBreachSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
