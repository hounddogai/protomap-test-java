package com.acme.finance.fpna.scenario.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedScenarioOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedScenarioOverrideStore store = BatchedScenarioOverrideStores.newMemoryBatchedScenarioOverrideStore();
        BatchedScenarioOverride item = BatchedScenarioOverrides.newBatchedScenarioOverride("code-23", "name-445");
        store.save(item);
        BatchedScenarioOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
