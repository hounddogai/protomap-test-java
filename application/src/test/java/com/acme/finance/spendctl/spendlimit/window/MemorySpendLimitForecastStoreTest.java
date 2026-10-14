package com.acme.finance.spendctl.spendlimit.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySpendLimitForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        SpendLimitForecastStore store = SpendLimitForecastStores.newMemorySpendLimitForecastStore();
        SpendLimitForecast item = SpendLimitForecasts.newSpendLimitForecast("code-20", "label-687");
        store.save(item);
        SpendLimitForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
