package com.acme.finance.credit.covenant.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantAuditTest {
    @Test
    void startsInNew() {
        CovenantAudit item = CovenantAudits.newCovenantAudit("code-262", "name-787");
        assertEquals(CovenantAuditStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        CovenantAudit item = CovenantAudits.newCovenantAudit("code-262", "name-787");
        try {
            item.moveTo(CovenantAuditStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantAuditStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CovenantAudit item = CovenantAudits.newCovenantAudit("code-262", "name-787");
        item.setStatus(CovenantAuditStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantAuditStatus.NEW), "move");
    }
}
