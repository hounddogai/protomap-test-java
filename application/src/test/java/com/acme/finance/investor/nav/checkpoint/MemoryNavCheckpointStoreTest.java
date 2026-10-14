package com.acme.finance.investor.nav.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNavCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        NavCheckpointStore store = NavCheckpointStores.newMemoryNavCheckpointStore();
        NavCheckpoint item = NavCheckpoints.newNavCheckpoint("code-220", "label-291");
        store.save(item);
        NavCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
