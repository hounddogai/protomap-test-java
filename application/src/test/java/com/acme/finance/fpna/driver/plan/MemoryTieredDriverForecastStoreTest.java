package com.acme.finance.fpna.driver.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredDriverForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredDriverForecastStore store = TieredDriverForecastStores.newMemoryTieredDriverForecastStore();
        TieredDriverForecast item = TieredDriverForecasts.newTieredDriverForecast("code-923", "name-419");
        store.save(item);
        TieredDriverForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
