package com.acme.finance.fpna.scenario.scenarioaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultScenarioScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultScenarioScheduleStore store = DefaultScenarioScheduleStores.newMemoryDefaultScenarioScheduleStore();
        DefaultScenarioSchedule item = DefaultScenarioSchedules.newDefaultScenarioSchedule("code-688", "name-907");
        store.save(item);
        DefaultScenarioSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
