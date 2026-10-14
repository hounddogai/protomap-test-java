package com.acme.finance.fpna.scenario.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScenarioCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        ScenarioCycleStore store = ScenarioCycleStores.newMemoryScenarioCycleStore();
        ScenarioCycle item = ScenarioCycles.newScenarioCycle("code-426", "name-405");
        store.save(item);
        ScenarioCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
