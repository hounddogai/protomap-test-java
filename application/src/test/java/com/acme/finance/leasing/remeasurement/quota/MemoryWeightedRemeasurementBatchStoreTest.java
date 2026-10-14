package com.acme.finance.leasing.remeasurement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedRemeasurementBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedRemeasurementBatchStore store = WeightedRemeasurementBatchStores.newMemoryWeightedRemeasurementBatchStore();
        WeightedRemeasurementBatch item = WeightedRemeasurementBatches.newWeightedRemeasurementBatch("code-235", "title-989");
        store.save(item);
        WeightedRemeasurementBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
