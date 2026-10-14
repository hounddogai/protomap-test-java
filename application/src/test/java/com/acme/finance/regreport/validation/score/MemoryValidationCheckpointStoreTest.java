package com.acme.finance.regreport.validation.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryValidationCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        ValidationCheckpointStore store = ValidationCheckpointStores.newMemoryValidationCheckpointStore();
        ValidationCheckpoint item = ValidationCheckpoints.newValidationCheckpoint("code-216", "label-443");
        store.save(item);
        ValidationCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
