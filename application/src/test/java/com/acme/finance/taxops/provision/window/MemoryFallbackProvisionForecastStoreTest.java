package com.acme.finance.taxops.provision.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackProvisionForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackProvisionForecastStore store = FallbackProvisionForecastStores.newMemoryFallbackProvisionForecastStore();
        FallbackProvisionForecast item = FallbackProvisionForecasts.newFallbackProvisionForecast("code-675", "name-900");
        store.save(item);
        FallbackProvisionForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
