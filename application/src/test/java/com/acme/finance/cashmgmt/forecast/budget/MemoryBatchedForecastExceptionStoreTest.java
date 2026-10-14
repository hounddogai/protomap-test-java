package com.acme.finance.cashmgmt.forecast.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedForecastExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedForecastExceptionStore store = BatchedForecastExceptionStores.newMemoryBatchedForecastExceptionStore();
        BatchedForecastException item = BatchedForecastExceptions.newBatchedForecastException("code-784", "name-585");
        store.save(item);
        BatchedForecastException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
