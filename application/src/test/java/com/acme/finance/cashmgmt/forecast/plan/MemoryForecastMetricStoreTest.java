package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastMetricStore store = ForecastMetricStores.newMemoryForecastMetricStore();
        ForecastMetric item = ForecastMetrics.newForecastMetric("code-444", "name-554");
        store.save(item);
        ForecastMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
