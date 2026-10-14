package com.acme.finance.fpna.driver.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDriverSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        DriverSnapshotStore store = DriverSnapshotStores.newMemoryDriverSnapshotStore();
        DriverSnapshot item = DriverSnapshots.newDriverSnapshot("code-85", "label-392");
        store.save(item);
        DriverSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
