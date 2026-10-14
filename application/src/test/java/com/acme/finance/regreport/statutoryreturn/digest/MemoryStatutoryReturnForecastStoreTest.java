package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStatutoryReturnForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        StatutoryReturnForecastStore store = StatutoryReturnForecastStores.newMemoryStatutoryReturnForecastStore();
        StatutoryReturnForecast item = StatutoryReturnForecasts.newStatutoryReturnForecast("code-509", "title-911");
        store.save(item);
        StatutoryReturnForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
