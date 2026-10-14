package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRemeasurementCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        RemeasurementCheckpointStore store = RemeasurementCheckpointStores.newMemoryRemeasurementCheckpointStore();
        RemeasurementCheckpoint item = RemeasurementCheckpoints.newRemeasurementCheckpoint("code-259", "title-620");
        store.save(item);
        RemeasurementCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
