package com.acme.finance.taxops.provision.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryProvisionForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        ProvisionForecastStore store = ProvisionForecastStores.newMemoryProvisionForecastStore();
        ProvisionForecast item = ProvisionForecasts.newProvisionForecast("code-814", "title-113");
        store.save(item);
        ProvisionForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
