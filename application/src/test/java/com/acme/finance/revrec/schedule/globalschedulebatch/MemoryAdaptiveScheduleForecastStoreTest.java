package com.acme.finance.revrec.schedule.globalschedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveScheduleForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveScheduleForecastStore store = AdaptiveScheduleForecastStores.newMemoryAdaptiveScheduleForecastStore();
        AdaptiveScheduleForecast item = AdaptiveScheduleForecasts.newAdaptiveScheduleForecast("code-744", "name-210");
        store.save(item);
        AdaptiveScheduleForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
