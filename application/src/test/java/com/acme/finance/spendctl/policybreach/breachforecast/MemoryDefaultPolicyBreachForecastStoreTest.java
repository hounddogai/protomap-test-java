package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultPolicyBreachForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultPolicyBreachForecastStore store = DefaultPolicyBreachForecastStores.newMemoryDefaultPolicyBreachForecastStore();
        DefaultPolicyBreachForecast item = DefaultPolicyBreachForecasts.newDefaultPolicyBreachForecast("code-251", "name-2");
        store.save(item);
        DefaultPolicyBreachForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
