package com.acme.finance.leasing.renewal.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRenewalForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        RenewalForecastStore store = RenewalForecastStores.newMemoryRenewalForecastStore();
        RenewalForecast item = RenewalForecasts.newRenewalForecast("code-42", "label-400");
        store.save(item);
        RenewalForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
