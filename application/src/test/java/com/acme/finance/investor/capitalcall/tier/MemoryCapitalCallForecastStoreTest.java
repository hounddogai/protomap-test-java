package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCapitalCallForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        CapitalCallForecastStore store = CapitalCallForecastStores.newMemoryCapitalCallForecastStore();
        CapitalCallForecast item = CapitalCallForecasts.newCapitalCallForecast("code-705", "label-381");
        store.save(item);
        CapitalCallForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
