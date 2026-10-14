package com.acme.finance.revrec.contract.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyContractForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyContractForecastStore store = LegacyContractForecastStores.newMemoryLegacyContractForecastStore();
        LegacyContractForecast item = LegacyContractForecasts.newLegacyContractForecast("code-704", "title-858");
        store.save(item);
        LegacyContractForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
