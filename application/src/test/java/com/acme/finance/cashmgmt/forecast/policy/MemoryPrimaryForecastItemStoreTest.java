package com.acme.finance.cashmgmt.forecast.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryForecastItemStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryForecastItemStore store = PrimaryForecastItemStores.newMemoryPrimaryForecastItemStore();
        PrimaryForecastItem item = PrimaryForecastItems.newPrimaryForecastItem("code-355", "label-87");
        store.save(item);
        PrimaryForecastItem found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
