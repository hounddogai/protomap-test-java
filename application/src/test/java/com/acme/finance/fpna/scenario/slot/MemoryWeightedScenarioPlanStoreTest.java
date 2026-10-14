package com.acme.finance.fpna.scenario.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedScenarioPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedScenarioPlanStore store = WeightedScenarioPlanStores.newMemoryWeightedScenarioPlanStore();
        WeightedScenarioPlan item = WeightedScenarioPlans.newWeightedScenarioPlan("code-539", "title-247");
        store.save(item);
        WeightedScenarioPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
