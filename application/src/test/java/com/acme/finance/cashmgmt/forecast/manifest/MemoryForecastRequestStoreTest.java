package com.acme.finance.cashmgmt.forecast.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastRequestStore store = ForecastRequestStores.newMemoryForecastRequestStore();
        ForecastRequest item = ForecastRequests.newForecastRequest("code-179", "name-783");
        store.save(item);
        ForecastRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
