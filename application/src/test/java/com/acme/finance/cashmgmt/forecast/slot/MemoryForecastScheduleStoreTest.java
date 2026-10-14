package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastScheduleStore store = ForecastScheduleStores.newMemoryForecastScheduleStore();
        ForecastSchedule item = ForecastSchedules.newForecastSchedule("code-169", "name-302");
        store.save(item);
        ForecastSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
