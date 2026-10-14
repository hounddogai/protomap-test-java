package com.acme.finance.fpna.driver.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDriverCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        DriverCheckpointStore store = DriverCheckpointStores.newMemoryDriverCheckpointStore();
        DriverCheckpoint item = DriverCheckpoints.newDriverCheckpoint("code-748", "name-6");
        store.save(item);
        DriverCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
