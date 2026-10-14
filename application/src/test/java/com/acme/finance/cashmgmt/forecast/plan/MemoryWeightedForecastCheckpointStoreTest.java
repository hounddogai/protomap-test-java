package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedForecastCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedForecastCheckpointStore store = WeightedForecastCheckpointStores.newMemoryWeightedForecastCheckpointStore();
        WeightedForecastCheckpoint item = WeightedForecastCheckpoints.newWeightedForecastCheckpoint("code-193", "label-339");
        store.save(item);
        WeightedForecastCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
