package com.acme.finance.cashmgmt.forecast.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastCheckpointStore store = ForecastCheckpointStores.newMemoryForecastCheckpointStore();
        ForecastCheckpoint item = ForecastCheckpoints.newForecastCheckpoint("code-197", "title-541");
        store.save(item);
        ForecastCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
