package com.acme.finance.fpna.scenario.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScenarioTierStoreTest {
    @Test
    void findsWhatItSaved() {
        ScenarioTierStore store = ScenarioTierStores.newMemoryScenarioTierStore();
        ScenarioTier item = ScenarioTiers.newScenarioTier("code-777", "label-366");
        store.save(item);
        ScenarioTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
