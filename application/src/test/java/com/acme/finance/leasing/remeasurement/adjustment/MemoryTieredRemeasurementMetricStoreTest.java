package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredRemeasurementMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredRemeasurementMetricStore store = TieredRemeasurementMetricStores.newMemoryTieredRemeasurementMetricStore();
        TieredRemeasurementMetric item = TieredRemeasurementMetrics.newTieredRemeasurementMetric("code-753", "name-432");
        store.save(item);
        TieredRemeasurementMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
