package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScenarioAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        ScenarioAuditStore store = ScenarioAuditStores.newMemoryScenarioAuditStore();
        ScenarioAudit item = ScenarioAudits.newScenarioAudit("code-297", "title-365");
        store.save(item);
        ScenarioAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
