package com.acme.finance.fpna.scenario.scenarioaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalScenarioAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalScenarioAuditStore store = RegionalScenarioAuditStores.newMemoryRegionalScenarioAuditStore();
        RegionalScenarioAudit item = RegionalScenarioAudits.newRegionalScenarioAudit("code-281", "name-991");
        store.save(item);
        RegionalScenarioAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
