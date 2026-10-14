package com.acme.finance.cashmgmt.sweep.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingSweepForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingSweepForecastStore store = RollingSweepForecastStores.newMemoryRollingSweepForecastStore();
        RollingSweepForecast item = RollingSweepForecasts.newRollingSweepForecast("code-608", "name-716");
        store.save(item);
        RollingSweepForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
