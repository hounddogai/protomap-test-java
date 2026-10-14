package com.acme.finance.fpna.scenario.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScenarioAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        ScenarioAllocationStore store = ScenarioAllocationStores.newMemoryScenarioAllocationStore();
        ScenarioAllocation item = ScenarioAllocations.newScenarioAllocation("code-369", "name-619");
        store.save(item);
        ScenarioAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
