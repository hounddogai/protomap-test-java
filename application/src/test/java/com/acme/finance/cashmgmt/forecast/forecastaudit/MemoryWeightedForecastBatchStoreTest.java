package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedForecastBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedForecastBatchStore store = WeightedForecastBatchStores.newMemoryWeightedForecastBatchStore();
        WeightedForecastBatch item = WeightedForecastBatches.newWeightedForecastBatch("code-162", "title-621");
        store.save(item);
        WeightedForecastBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
