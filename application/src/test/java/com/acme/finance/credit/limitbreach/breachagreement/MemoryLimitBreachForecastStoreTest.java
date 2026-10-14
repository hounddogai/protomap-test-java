package com.acme.finance.credit.limitbreach.breachagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLimitBreachForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        LimitBreachForecastStore store = LimitBreachForecastStores.newMemoryLimitBreachForecastStore();
        LimitBreachForecast item = LimitBreachForecasts.newLimitBreachForecast("code-59", "label-779");
        store.save(item);
        LimitBreachForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
