package com.acme.finance.regreport.validation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedValidationCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedValidationCheckpointStore store = WeightedValidationCheckpointStores.newMemoryWeightedValidationCheckpointStore();
        WeightedValidationCheckpoint item = WeightedValidationCheckpoints.newWeightedValidationCheckpoint("code-557", "title-495");
        store.save(item);
        WeightedValidationCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
