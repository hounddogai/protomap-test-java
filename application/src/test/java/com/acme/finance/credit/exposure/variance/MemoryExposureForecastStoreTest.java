package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryExposureForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        ExposureForecastStore store = ExposureForecastStores.newMemoryExposureForecastStore();
        ExposureForecast item = ExposureForecasts.newExposureForecast("code-15", "name-209");
        store.save(item);
        ExposureForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
