package com.acme.finance.leasing.renewal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualRenewalForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualRenewalForecastStore store = ManualRenewalForecastStores.newMemoryManualRenewalForecastStore();
        ManualRenewalForecast item = ManualRenewalForecasts.newManualRenewalForecast("code-106", "name-526");
        store.save(item);
        ManualRenewalForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
