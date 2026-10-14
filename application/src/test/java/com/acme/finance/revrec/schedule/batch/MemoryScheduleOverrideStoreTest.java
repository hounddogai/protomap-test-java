package com.acme.finance.revrec.schedule.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduleOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduleOverrideStore store = ScheduleOverrideStores.newMemoryScheduleOverrideStore();
        ScheduleOverride item = ScheduleOverrides.newScheduleOverride("code-274", "label-574");
        store.save(item);
        ScheduleOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
