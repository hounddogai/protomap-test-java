package com.acme.finance.investor.capitalcall.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallAuditTest {
    @Test
    void startsInPlanned() {
        CapitalCallAudit item = CapitalCallAudits.newCapitalCallAudit("code-151", "label-900");
        assertEquals(CapitalCallAuditStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        CapitalCallAudit item = CapitalCallAudits.newCapitalCallAudit("code-151", "label-900");
        try {
            item.moveTo(CapitalCallAuditStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallAuditStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        CapitalCallAudit item = CapitalCallAudits.newCapitalCallAudit("code-151", "label-900");
        item.setStatus(CapitalCallAuditStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallAuditStatus.PLANNED), "move");
    }
}
