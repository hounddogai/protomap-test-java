package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledReconciliationAuditTest {
    @Test
    void startsInRequested() {
        ScheduledReconciliationAudit item = ScheduledReconciliationAudits.newScheduledReconciliationAudit("code-671", "name-149");
        assertEquals(ScheduledReconciliationAuditStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ScheduledReconciliationAudit item = ScheduledReconciliationAudits.newScheduledReconciliationAudit("code-671", "name-149");
        try {
            item.moveTo(ScheduledReconciliationAuditStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledReconciliationAuditStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ScheduledReconciliationAudit item = ScheduledReconciliationAudits.newScheduledReconciliationAudit("code-671", "name-149");
        item.setStatus(ScheduledReconciliationAuditStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledReconciliationAuditStatus.REQUESTED), "move");
    }
}
