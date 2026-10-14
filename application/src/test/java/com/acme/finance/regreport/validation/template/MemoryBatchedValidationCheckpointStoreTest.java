package com.acme.finance.regreport.validation.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedValidationCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedValidationCheckpointStore store = BatchedValidationCheckpointStores.newMemoryBatchedValidationCheckpointStore();
        BatchedValidationCheckpoint item = BatchedValidationCheckpoints.newBatchedValidationCheckpoint("code-139", "title-972");
        store.save(item);
        BatchedValidationCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
