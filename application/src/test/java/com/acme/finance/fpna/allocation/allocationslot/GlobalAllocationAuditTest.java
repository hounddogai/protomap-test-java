package com.acme.finance.fpna.allocation.allocationslot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalAllocationAuditTest {
    @Test
    void startsInCreated() {
        GlobalAllocationAudit item = GlobalAllocationAudits.newGlobalAllocationAudit("code-636", "title-689");
        assertEquals(GlobalAllocationAuditStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        GlobalAllocationAudit item = GlobalAllocationAudits.newGlobalAllocationAudit("code-636", "title-689");
        try {
            item.moveTo(GlobalAllocationAuditStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalAllocationAuditStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        GlobalAllocationAudit item = GlobalAllocationAudits.newGlobalAllocationAudit("code-636", "title-689");
        item.setStatus(GlobalAllocationAuditStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalAllocationAuditStatus.CREATED), "move");
    }
}
