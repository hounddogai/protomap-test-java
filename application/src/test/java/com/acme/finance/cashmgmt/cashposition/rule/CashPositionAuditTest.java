package com.acme.finance.cashmgmt.cashposition.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionAuditTest {
    @Test
    void startsInProposed() {
        CashPositionAudit item = CashPositionAudits.newCashPositionAudit("code-570", "name-662");
        assertEquals(CashPositionAuditStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        CashPositionAudit item = CashPositionAudits.newCashPositionAudit("code-570", "name-662");
        try {
            item.moveTo(CashPositionAuditStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionAuditStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CashPositionAudit item = CashPositionAudits.newCashPositionAudit("code-570", "name-662");
        item.setStatus(CashPositionAuditStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionAuditStatus.PROPOSED), "move");
    }
}
