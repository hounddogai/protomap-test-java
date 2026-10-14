package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantForecastStore store = CovenantForecastStores.newMemoryCovenantForecastStore();
        CovenantForecast item = CovenantForecasts.newCovenantForecast("code-432", "title-710");
        store.save(item);
        CovenantForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
