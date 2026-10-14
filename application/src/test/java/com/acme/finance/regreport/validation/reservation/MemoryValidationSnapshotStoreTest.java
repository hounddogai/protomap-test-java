package com.acme.finance.regreport.validation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryValidationSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        ValidationSnapshotStore store = ValidationSnapshotStores.newMemoryValidationSnapshotStore();
        ValidationSnapshot item = ValidationSnapshots.newValidationSnapshot("code-236", "title-346");
        store.save(item);
        ValidationSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
