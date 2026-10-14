package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastVarianceStore store = ForecastVarianceStores.newMemoryForecastVarianceStore();
        ForecastVariance item = ForecastVariances.newForecastVariance("code-136", "title-308");
        store.save(item);
        ForecastVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
