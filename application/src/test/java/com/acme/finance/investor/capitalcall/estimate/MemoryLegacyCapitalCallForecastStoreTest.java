package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyCapitalCallForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyCapitalCallForecastStore store = LegacyCapitalCallForecastStores.newMemoryLegacyCapitalCallForecastStore();
        LegacyCapitalCallForecast item = LegacyCapitalCallForecasts.newLegacyCapitalCallForecast("code-51", "title-34");
        store.save(item);
        LegacyCapitalCallForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
