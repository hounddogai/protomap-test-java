package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveForecastBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveForecastBatchStore store = AdaptiveForecastBatchStores.newMemoryAdaptiveForecastBatchStore();
        AdaptiveForecastBatch item = AdaptiveForecastBatches.newAdaptiveForecastBatch("code-83", "name-862");
        store.save(item);
        AdaptiveForecastBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
