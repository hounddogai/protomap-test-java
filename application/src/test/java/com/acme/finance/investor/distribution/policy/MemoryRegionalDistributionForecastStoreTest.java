package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalDistributionForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalDistributionForecastStore store = RegionalDistributionForecastStores.newMemoryRegionalDistributionForecastStore();
        RegionalDistributionForecast item = RegionalDistributionForecasts.newRegionalDistributionForecast("code-534", "title-779");
        store.save(item);
        RegionalDistributionForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
