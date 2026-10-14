package com.acme.finance.fpna.scenario.scenarioaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalScenarioAuditTest {
    @Test
    void startsInIdle() {
        RegionalScenarioAudit item = RegionalScenarioAudits.newRegionalScenarioAudit("code-281", "name-991");
        assertEquals(RegionalScenarioAuditStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        RegionalScenarioAudit item = RegionalScenarioAudits.newRegionalScenarioAudit("code-281", "name-991");
        try {
            item.moveTo(RegionalScenarioAuditStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalScenarioAuditStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RegionalScenarioAudit item = RegionalScenarioAudits.newRegionalScenarioAudit("code-281", "name-991");
        item.setStatus(RegionalScenarioAuditStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalScenarioAuditStatus.IDLE), "move");
    }
}
