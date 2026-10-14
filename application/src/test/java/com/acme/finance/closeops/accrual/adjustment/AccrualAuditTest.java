package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualAuditTest {
    @Test
    void startsInDraft() {
        AccrualAudit item = AccrualAudits.newAccrualAudit("code-52", "name-584");
        assertEquals(AccrualAuditStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        AccrualAudit item = AccrualAudits.newAccrualAudit("code-52", "name-584");
        try {
            item.moveTo(AccrualAuditStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualAuditStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AccrualAudit item = AccrualAudits.newAccrualAudit("code-52", "name-584");
        item.setStatus(AccrualAuditStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualAuditStatus.DRAFT), "move");
    }
}
