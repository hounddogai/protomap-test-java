package com.acme.finance.fpna.variance.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVarianceForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        VarianceForecastStore store = VarianceForecastStores.newMemoryVarianceForecastStore();
        VarianceForecast item = VarianceForecasts.newVarianceForecast("code-168", "label-800");
        store.save(item);
        VarianceForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
