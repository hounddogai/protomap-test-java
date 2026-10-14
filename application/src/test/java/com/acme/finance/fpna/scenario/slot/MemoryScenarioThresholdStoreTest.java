package com.acme.finance.fpna.scenario.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScenarioThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        ScenarioThresholdStore store = ScenarioThresholdStores.newMemoryScenarioThresholdStore();
        ScenarioThreshold item = ScenarioThresholds.newScenarioThreshold("code-369", "name-26");
        store.save(item);
        ScenarioThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
