package com.acme.finance.fpna.scenario.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualScenarioScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualScenarioScheduleStore store = ManualScenarioScheduleStores.newMemoryManualScenarioScheduleStore();
        ManualScenarioSchedule item = ManualScenarioSchedules.newManualScenarioSchedule("code-798", "title-424");
        store.save(item);
        ManualScenarioSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
