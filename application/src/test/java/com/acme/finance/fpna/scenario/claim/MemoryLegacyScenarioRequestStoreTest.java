package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyScenarioRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyScenarioRequestStore store = LegacyScenarioRequestStores.newMemoryLegacyScenarioRequestStore();
        LegacyScenarioRequest item = LegacyScenarioRequests.newLegacyScenarioRequest("code-336", "title-929");
        store.save(item);
        LegacyScenarioRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
