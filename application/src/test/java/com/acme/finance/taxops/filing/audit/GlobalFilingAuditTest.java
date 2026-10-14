package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalFilingAuditTest {
    @Test
    void startsInPlanned() {
        GlobalFilingAudit item = GlobalFilingAudits.newGlobalFilingAudit("code-314", "label-464");
        assertEquals(GlobalFilingAuditStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        GlobalFilingAudit item = GlobalFilingAudits.newGlobalFilingAudit("code-314", "label-464");
        try {
            item.moveTo(GlobalFilingAuditStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalFilingAuditStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        GlobalFilingAudit item = GlobalFilingAudits.newGlobalFilingAudit("code-314", "label-464");
        item.setStatus(GlobalFilingAuditStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalFilingAuditStatus.PLANNED), "move");
    }
}
