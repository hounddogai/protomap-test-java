package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingAuditTest {
    @Test
    void startsInNew() {
        WithholdingAudit item = WithholdingAudits.newWithholdingAudit("code-535", "label-737");
        assertEquals(WithholdingAuditStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        WithholdingAudit item = WithholdingAudits.newWithholdingAudit("code-535", "label-737");
        try {
            item.moveTo(WithholdingAuditStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingAuditStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WithholdingAudit item = WithholdingAudits.newWithholdingAudit("code-535", "label-737");
        item.setStatus(WithholdingAuditStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingAuditStatus.NEW), "move");
    }
}
