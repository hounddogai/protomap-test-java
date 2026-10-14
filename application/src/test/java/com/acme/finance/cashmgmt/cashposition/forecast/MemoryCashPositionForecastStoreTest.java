package com.acme.finance.cashmgmt.cashposition.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionForecastStore store = CashPositionForecastStores.newMemoryCashPositionForecastStore();
        CashPositionForecast item = CashPositionForecasts.newCashPositionForecast("code-517", "title-667");
        store.save(item);
        CashPositionForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
