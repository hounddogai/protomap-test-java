package com.acme.finance.cashmgmt.sweep.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredSweepForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredSweepForecastStore store = TieredSweepForecastStores.newMemoryTieredSweepForecastStore();
        TieredSweepForecast item = TieredSweepForecasts.newTieredSweepForecast("code-552", "title-403");
        store.save(item);
        TieredSweepForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
