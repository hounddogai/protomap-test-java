package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainAssignmentTest {
    @Test
    void startsInRequested() {
        ApprovalChainAssignment item = ApprovalChainAssignments.newApprovalChainAssignment("code-820", "title-300");
        assertEquals(ApprovalChainAssignmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        ApprovalChainAssignment item = ApprovalChainAssignments.newApprovalChainAssignment("code-820", "title-300");
        try {
            item.moveTo(ApprovalChainAssignmentStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainAssignmentStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ApprovalChainAssignment item = ApprovalChainAssignments.newApprovalChainAssignment("code-820", "title-300");
        item.setStatus(ApprovalChainAssignmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainAssignmentStatus.REQUESTED), "move");
    }
}
