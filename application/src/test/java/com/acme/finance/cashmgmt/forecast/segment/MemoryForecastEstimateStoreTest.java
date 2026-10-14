package com.acme.finance.cashmgmt.forecast.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastEstimateStore store = ForecastEstimateStores.newMemoryForecastEstimateStore();
        ForecastEstimate item = ForecastEstimates.newForecastEstimate("code-921", "title-534");
        store.save(item);
        ForecastEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
