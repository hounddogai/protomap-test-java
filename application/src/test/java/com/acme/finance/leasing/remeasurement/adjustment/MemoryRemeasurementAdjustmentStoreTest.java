package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRemeasurementAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        RemeasurementAdjustmentStore store = RemeasurementAdjustmentStores.newMemoryRemeasurementAdjustmentStore();
        RemeasurementAdjustment item = RemeasurementAdjustments.newRemeasurementAdjustment("code-706", "label-888");
        store.save(item);
        RemeasurementAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
