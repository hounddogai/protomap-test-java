package com.acme.finance.credit.exposure.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedExposureForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedExposureForecastStore store = CappedExposureForecastStores.newMemoryCappedExposureForecastStore();
        CappedExposureForecast item = CappedExposureForecasts.newCappedExposureForecast("code-694", "label-861");
        store.save(item);
        CappedExposureForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
