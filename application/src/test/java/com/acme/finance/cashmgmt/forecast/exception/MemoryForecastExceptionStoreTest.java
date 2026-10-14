package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastExceptionStore store = ForecastExceptionStores.newMemoryForecastExceptionStore();
        ForecastException item = ForecastExceptions.newForecastException("code-352", "label-225");
        store.save(item);
        ForecastException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
