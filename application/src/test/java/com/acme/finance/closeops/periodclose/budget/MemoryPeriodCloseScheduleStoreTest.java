package com.acme.finance.closeops.periodclose.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodCloseScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodCloseScheduleStore store = PeriodCloseScheduleStores.newMemoryPeriodCloseScheduleStore();
        PeriodCloseSchedule item = PeriodCloseSchedules.newPeriodCloseSchedule("code-128", "name-812");
        store.save(item);
        PeriodCloseSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
