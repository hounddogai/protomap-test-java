package com.acme.finance.fpna.scenario.scenariotemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingScenarioCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingScenarioCycleStore store = RollingScenarioCycleStores.newMemoryRollingScenarioCycleStore();
        RollingScenarioCycle item = RollingScenarioCycles.newRollingScenarioCycle("code-86", "name-933");
        store.save(item);
        RollingScenarioCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
