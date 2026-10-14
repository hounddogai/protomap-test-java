package com.acme.finance.taxops.filing.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingForecastStore store = FilingForecastStores.newMemoryFilingForecastStore();
        FilingForecast item = FilingForecasts.newFilingForecast("code-745", "label-883");
        store.save(item);
        FilingForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
