package com.acme.finance.closeops.periodclose.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodCloseForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodCloseForecastStore store = PeriodCloseForecastStores.newMemoryPeriodCloseForecastStore();
        PeriodCloseForecast item = PeriodCloseForecasts.newPeriodCloseForecast("code-700", "name-560");
        store.save(item);
        PeriodCloseForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
