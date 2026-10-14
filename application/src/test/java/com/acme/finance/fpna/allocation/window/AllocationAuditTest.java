package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationAuditTest {
    @Test
    void startsInRequested() {
        AllocationAudit item = AllocationAudits.newAllocationAudit("code-187", "title-980");
        assertEquals(AllocationAuditStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        AllocationAudit item = AllocationAudits.newAllocationAudit("code-187", "title-980");
        try {
            item.moveTo(AllocationAuditStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationAuditStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AllocationAudit item = AllocationAudits.newAllocationAudit("code-187", "title-980");
        item.setStatus(AllocationAuditStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationAuditStatus.REQUESTED), "move");
    }
}
