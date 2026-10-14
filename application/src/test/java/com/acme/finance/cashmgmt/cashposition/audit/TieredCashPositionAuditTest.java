package com.acme.finance.cashmgmt.cashposition.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredCashPositionAuditTest {
    @Test
    void startsInPlanned() {
        TieredCashPositionAudit item = TieredCashPositionAudits.newTieredCashPositionAudit("code-504", "title-50");
        assertEquals(TieredCashPositionAuditStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        TieredCashPositionAudit item = TieredCashPositionAudits.newTieredCashPositionAudit("code-504", "title-50");
        try {
            item.moveTo(TieredCashPositionAuditStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredCashPositionAuditStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TieredCashPositionAudit item = TieredCashPositionAudits.newTieredCashPositionAudit("code-504", "title-50");
        item.setStatus(TieredCashPositionAuditStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredCashPositionAuditStatus.PLANNED), "move");
    }
}
