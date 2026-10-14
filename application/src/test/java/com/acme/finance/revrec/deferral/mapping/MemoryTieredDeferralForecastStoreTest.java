package com.acme.finance.revrec.deferral.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredDeferralForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredDeferralForecastStore store = TieredDeferralForecastStores.newMemoryTieredDeferralForecastStore();
        TieredDeferralForecast item = TieredDeferralForecasts.newTieredDeferralForecast("code-979", "name-640");
        store.save(item);
        TieredDeferralForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
