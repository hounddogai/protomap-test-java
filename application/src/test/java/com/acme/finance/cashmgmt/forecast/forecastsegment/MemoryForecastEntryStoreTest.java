package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastEntryStore store = ForecastEntryStores.newMemoryForecastEntryStore();
        ForecastEntry item = ForecastEntries.newForecastEntry("code-374", "name-803");
        store.save(item);
        ForecastEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
