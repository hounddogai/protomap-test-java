package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySchedulePreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        SchedulePreferenceStore store = SchedulePreferenceStores.newMemorySchedulePreferenceStore();
        SchedulePreference item = SchedulePreferences.newSchedulePreference("code-65", "title-399");
        store.save(item);
        SchedulePreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
