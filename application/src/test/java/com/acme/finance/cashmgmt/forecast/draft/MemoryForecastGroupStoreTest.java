package com.acme.finance.cashmgmt.forecast.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastGroupStore store = ForecastGroupStores.newMemoryForecastGroupStore();
        ForecastGroup item = ForecastGroups.newForecastGroup("code-796", "label-925");
        store.save(item);
        ForecastGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
