package com.acme.finance.closeops.periodclose.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedPeriodCloseAuditTest {
    @Test
    void startsInNew() {
        CappedPeriodCloseAudit item = CappedPeriodCloseAudits.newCappedPeriodCloseAudit("code-770", "name-283");
        assertEquals(CappedPeriodCloseAuditStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        CappedPeriodCloseAudit item = CappedPeriodCloseAudits.newCappedPeriodCloseAudit("code-770", "name-283");
        try {
            item.moveTo(CappedPeriodCloseAuditStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedPeriodCloseAuditStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CappedPeriodCloseAudit item = CappedPeriodCloseAudits.newCappedPeriodCloseAudit("code-770", "name-283");
        item.setStatus(CappedPeriodCloseAuditStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedPeriodCloseAuditStatus.NEW), "move");
    }
}
