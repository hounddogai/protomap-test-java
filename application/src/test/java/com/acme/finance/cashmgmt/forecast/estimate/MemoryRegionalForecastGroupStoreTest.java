package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalForecastGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalForecastGroupStore store = RegionalForecastGroupStores.newMemoryRegionalForecastGroupStore();
        RegionalForecastGroup item = RegionalForecastGroups.newRegionalForecastGroup("code-960", "title-77");
        store.save(item);
        RegionalForecastGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
