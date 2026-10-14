package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualRightOfUseAuditTest {
    @Test
    void startsInPlanned() {
        ManualRightOfUseAudit item = ManualRightOfUseAudits.newManualRightOfUseAudit("code-519", "label-21");
        assertEquals(ManualRightOfUseAuditStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        ManualRightOfUseAudit item = ManualRightOfUseAudits.newManualRightOfUseAudit("code-519", "label-21");
        try {
            item.moveTo(ManualRightOfUseAuditStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualRightOfUseAuditStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ManualRightOfUseAudit item = ManualRightOfUseAudits.newManualRightOfUseAudit("code-519", "label-21");
        item.setStatus(ManualRightOfUseAuditStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualRightOfUseAuditStatus.PLANNED), "move");
    }
}
