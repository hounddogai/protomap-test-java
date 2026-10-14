package com.acme.finance.fpna.scenario.scenariotemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalScenarioVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalScenarioVarianceStore store = GlobalScenarioVarianceStores.newMemoryGlobalScenarioVarianceStore();
        GlobalScenarioVariance item = GlobalScenarioVariances.newGlobalScenarioVariance("code-986", "label-310");
        store.save(item);
        GlobalScenarioVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
