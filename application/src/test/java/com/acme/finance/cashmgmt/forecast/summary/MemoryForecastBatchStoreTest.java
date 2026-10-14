package com.acme.finance.cashmgmt.forecast.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastBatchStore store = ForecastBatchStores.newMemoryForecastBatchStore();
        ForecastBatch item = ForecastBatches.newForecastBatch("code-252", "label-532");
        store.save(item);
        ForecastBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
