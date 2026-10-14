package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyCovenantForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyCovenantForecastStore store = LegacyCovenantForecastStores.newMemoryLegacyCovenantForecastStore();
        LegacyCovenantForecast item = LegacyCovenantForecasts.newLegacyCovenantForecast("code-609", "title-882");
        store.save(item);
        LegacyCovenantForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
