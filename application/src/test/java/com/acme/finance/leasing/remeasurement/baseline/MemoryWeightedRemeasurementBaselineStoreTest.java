package com.acme.finance.leasing.remeasurement.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedRemeasurementBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedRemeasurementBaselineStore store = WeightedRemeasurementBaselineStores.newMemoryWeightedRemeasurementBaselineStore();
        WeightedRemeasurementBaseline item = WeightedRemeasurementBaselines.newWeightedRemeasurementBaseline("code-307", "label-882");
        store.save(item);
        WeightedRemeasurementBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
