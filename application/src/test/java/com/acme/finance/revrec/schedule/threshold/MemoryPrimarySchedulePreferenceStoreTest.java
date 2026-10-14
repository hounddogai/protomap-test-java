package com.acme.finance.revrec.schedule.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimarySchedulePreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimarySchedulePreferenceStore store = PrimarySchedulePreferenceStores.newMemoryPrimarySchedulePreferenceStore();
        PrimarySchedulePreference item = PrimarySchedulePreferences.newPrimarySchedulePreference("code-879", "title-394");
        store.save(item);
        PrimarySchedulePreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
