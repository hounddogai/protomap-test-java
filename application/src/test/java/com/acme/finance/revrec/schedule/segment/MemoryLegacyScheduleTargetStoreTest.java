package com.acme.finance.revrec.schedule.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyScheduleTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyScheduleTargetStore store = LegacyScheduleTargetStores.newMemoryLegacyScheduleTargetStore();
        LegacyScheduleTarget item = LegacyScheduleTargets.newLegacyScheduleTarget("code-152", "name-513");
        store.save(item);
        LegacyScheduleTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
