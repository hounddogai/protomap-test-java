package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRemeasurementBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        RemeasurementBatchStore store = RemeasurementBatchStores.newMemoryRemeasurementBatchStore();
        RemeasurementBatch item = RemeasurementBatches.newRemeasurementBatch("code-193", "name-244");
        store.save(item);
        RemeasurementBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
