package com.acme.finance.revrec.deferral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralForecastStore store = DeferralForecastStores.newMemoryDeferralForecastStore();
        DeferralForecast item = DeferralForecasts.newDeferralForecast("code-853", "label-512");
        store.save(item);
        DeferralForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
