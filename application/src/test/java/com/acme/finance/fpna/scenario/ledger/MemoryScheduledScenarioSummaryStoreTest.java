package com.acme.finance.fpna.scenario.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledScenarioSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledScenarioSummaryStore store = ScheduledScenarioSummaryStores.newMemoryScheduledScenarioSummaryStore();
        ScheduledScenarioSummary item = ScheduledScenarioSummaries.newScheduledScenarioSummary("code-675", "title-411");
        store.save(item);
        ScheduledScenarioSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
