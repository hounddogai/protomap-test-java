package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioAuditTest {
    @Test
    void startsInDraft() {
        ScenarioAudit item = ScenarioAudits.newScenarioAudit("code-297", "title-365");
        assertEquals(ScenarioAuditStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        ScenarioAudit item = ScenarioAudits.newScenarioAudit("code-297", "title-365");
        try {
            item.moveTo(ScenarioAuditStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioAuditStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ScenarioAudit item = ScenarioAudits.newScenarioAudit("code-297", "title-365");
        item.setStatus(ScenarioAuditStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioAuditStatus.DRAFT), "move");
    }
}
