package com.acme.finance.fpna.scenario.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScenarioBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        ScenarioBaselineStore store = ScenarioBaselineStores.newMemoryScenarioBaselineStore();
        ScenarioBaseline item = ScenarioBaselines.newScenarioBaseline("code-970", "name-362");
        store.save(item);
        ScenarioBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
