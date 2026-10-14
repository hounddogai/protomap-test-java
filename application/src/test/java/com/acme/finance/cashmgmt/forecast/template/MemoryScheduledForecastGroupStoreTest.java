package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledForecastGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledForecastGroupStore store = ScheduledForecastGroupStores.newMemoryScheduledForecastGroupStore();
        ScheduledForecastGroup item = ScheduledForecastGroups.newScheduledForecastGroup("code-788", "label-12");
        store.save(item);
        ScheduledForecastGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
