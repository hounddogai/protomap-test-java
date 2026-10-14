package com.acme.finance.taxops.withholding.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingForecastStore store = WithholdingForecastStores.newMemoryWithholdingForecastStore();
        WithholdingForecast item = WithholdingForecasts.newWithholdingForecast("code-43", "title-426");
        store.save(item);
        WithholdingForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
