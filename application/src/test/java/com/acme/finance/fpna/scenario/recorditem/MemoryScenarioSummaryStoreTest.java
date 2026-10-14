package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScenarioSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        ScenarioSummaryStore store = ScenarioSummaryStores.newMemoryScenarioSummaryStore();
        ScenarioSummary item = ScenarioSummaries.newScenarioSummary("code-928", "name-135");
        store.save(item);
        ScenarioSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
