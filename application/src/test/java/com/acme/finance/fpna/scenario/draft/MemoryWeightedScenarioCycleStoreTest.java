package com.acme.finance.fpna.scenario.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedScenarioCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedScenarioCycleStore store = WeightedScenarioCycleStores.newMemoryWeightedScenarioCycleStore();
        WeightedScenarioCycle item = WeightedScenarioCycles.newWeightedScenarioCycle("code-610", "label-177");
        store.save(item);
        WeightedScenarioCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
