package com.acme.finance.regreport.validation.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedValidationThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedValidationThresholdStore store = BatchedValidationThresholdStores.newMemoryBatchedValidationThresholdStore();
        BatchedValidationThreshold item = BatchedValidationThresholds.newBatchedValidationThreshold("code-243", "title-488");
        store.save(item);
        BatchedValidationThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
