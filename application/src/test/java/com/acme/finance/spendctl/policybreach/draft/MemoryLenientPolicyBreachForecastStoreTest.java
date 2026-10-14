package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientPolicyBreachForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientPolicyBreachForecastStore store = LenientPolicyBreachForecastStores.newMemoryLenientPolicyBreachForecastStore();
        LenientPolicyBreachForecast item = LenientPolicyBreachForecasts.newLenientPolicyBreachForecast("code-894", "label-864");
        store.save(item);
        LenientPolicyBreachForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
