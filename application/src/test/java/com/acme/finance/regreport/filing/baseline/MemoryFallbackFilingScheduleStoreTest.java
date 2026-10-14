package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackFilingScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackFilingScheduleStore store = FallbackFilingScheduleStores.newMemoryFallbackFilingScheduleStore();
        FallbackFilingSchedule item = FallbackFilingSchedules.newFallbackFilingSchedule("code-923", "name-725");
        store.save(item);
        FallbackFilingSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
