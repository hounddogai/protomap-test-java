package com.acme.finance.revrec.deferral.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualDeferralForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualDeferralForecastStore store = ManualDeferralForecastStores.newMemoryManualDeferralForecastStore();
        ManualDeferralForecast item = ManualDeferralForecasts.newManualDeferralForecast("code-202", "label-597");
        store.save(item);
        ManualDeferralForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
