package com.acme.finance.fpna.scenario.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScenarioScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        ScenarioScheduleStore store = ScenarioScheduleStores.newMemoryScenarioScheduleStore();
        ScenarioSchedule item = ScenarioSchedules.newScenarioSchedule("code-154", "title-128");
        store.save(item);
        ScenarioSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
