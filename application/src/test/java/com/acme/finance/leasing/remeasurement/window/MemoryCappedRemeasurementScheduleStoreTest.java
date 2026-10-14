package com.acme.finance.leasing.remeasurement.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedRemeasurementScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedRemeasurementScheduleStore store = CappedRemeasurementScheduleStores.newMemoryCappedRemeasurementScheduleStore();
        CappedRemeasurementSchedule item = CappedRemeasurementSchedules.newCappedRemeasurementSchedule("code-458", "title-890");
        store.save(item);
        CappedRemeasurementSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
