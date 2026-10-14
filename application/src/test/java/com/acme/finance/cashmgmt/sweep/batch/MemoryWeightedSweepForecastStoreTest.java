package com.acme.finance.cashmgmt.sweep.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedSweepForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedSweepForecastStore store = WeightedSweepForecastStores.newMemoryWeightedSweepForecastStore();
        WeightedSweepForecast item = WeightedSweepForecasts.newWeightedSweepForecast("code-883", "label-226");
        store.save(item);
        WeightedSweepForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
