package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultForecastTierStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultForecastTierStore store = DefaultForecastTierStores.newMemoryDefaultForecastTierStore();
        DefaultForecastTier item = DefaultForecastTiers.newDefaultForecastTier("code-615", "label-757");
        store.save(item);
        DefaultForecastTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
