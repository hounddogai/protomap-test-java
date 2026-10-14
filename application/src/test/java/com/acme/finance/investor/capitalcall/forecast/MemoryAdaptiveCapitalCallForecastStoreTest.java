package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveCapitalCallForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveCapitalCallForecastStore store = AdaptiveCapitalCallForecastStores.newMemoryAdaptiveCapitalCallForecastStore();
        AdaptiveCapitalCallForecast item = AdaptiveCapitalCallForecasts.newAdaptiveCapitalCallForecast("code-205", "title-539");
        store.save(item);
        AdaptiveCapitalCallForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
