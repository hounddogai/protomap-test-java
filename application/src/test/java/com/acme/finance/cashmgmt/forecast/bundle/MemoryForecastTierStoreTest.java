package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastTierStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastTierStore store = ForecastTierStores.newMemoryForecastTierStore();
        ForecastTier item = ForecastTiers.newForecastTier("code-209", "title-650");
        store.save(item);
        ForecastTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
