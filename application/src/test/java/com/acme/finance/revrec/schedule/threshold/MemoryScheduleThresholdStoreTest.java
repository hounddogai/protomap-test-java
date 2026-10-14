package com.acme.finance.revrec.schedule.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduleThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduleThresholdStore store = ScheduleThresholdStores.newMemoryScheduleThresholdStore();
        ScheduleThreshold item = ScheduleThresholds.newScheduleThreshold("code-985", "title-92");
        store.save(item);
        ScheduleThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
