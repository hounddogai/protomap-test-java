package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanForecastStore store = HeadcountPlanForecastStores.newMemoryHeadcountPlanForecastStore();
        HeadcountPlanForecast item = HeadcountPlanForecasts.newHeadcountPlanForecast("code-849", "name-760");
        store.save(item);
        HeadcountPlanForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
