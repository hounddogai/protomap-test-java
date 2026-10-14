package com.acme.finance.revrec.schedule.schedulesummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduleMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduleMappingStore store = ScheduleMappingStores.newMemoryScheduleMappingStore();
        ScheduleMapping item = ScheduleMappings.newScheduleMapping("code-343", "title-538");
        store.save(item);
        ScheduleMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
