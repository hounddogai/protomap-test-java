package com.acme.finance.cashmgmt.forecast.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastRollupStore store = ForecastRollupStores.newMemoryForecastRollupStore();
        ForecastRollup item = ForecastRollups.newForecastRollup("code-987", "label-287");
        store.save(item);
        ForecastRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
