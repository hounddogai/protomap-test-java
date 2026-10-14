package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultScenarioWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultScenarioWindowStore store = DefaultScenarioWindowStores.newMemoryDefaultScenarioWindowStore();
        DefaultScenarioWindow item = DefaultScenarioWindows.newDefaultScenarioWindow("code-716", "name-423");
        store.save(item);
        DefaultScenarioWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
