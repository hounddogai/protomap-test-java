package com.acme.finance.cashmgmt.sweep.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySweepCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        SweepCheckpointStore store = SweepCheckpointStores.newMemorySweepCheckpointStore();
        SweepCheckpoint item = SweepCheckpoints.newSweepCheckpoint("code-493", "title-89");
        store.save(item);
        SweepCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
