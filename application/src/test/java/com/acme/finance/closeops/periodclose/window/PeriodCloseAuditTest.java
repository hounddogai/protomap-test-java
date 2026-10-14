package com.acme.finance.closeops.periodclose.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseAuditTest {
    @Test
    void startsInNew() {
        PeriodCloseAudit item = PeriodCloseAudits.newPeriodCloseAudit("code-357", "name-510");
        assertEquals(PeriodCloseAuditStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        PeriodCloseAudit item = PeriodCloseAudits.newPeriodCloseAudit("code-357", "name-510");
        try {
            item.moveTo(PeriodCloseAuditStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseAuditStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PeriodCloseAudit item = PeriodCloseAudits.newPeriodCloseAudit("code-357", "name-510");
        item.setStatus(PeriodCloseAuditStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseAuditStatus.NEW), "move");
    }
}
