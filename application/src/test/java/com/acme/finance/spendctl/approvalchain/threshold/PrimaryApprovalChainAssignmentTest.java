package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryApprovalChainAssignmentTest {
    @Test
    void startsInOpen() {
        PrimaryApprovalChainAssignment item = PrimaryApprovalChainAssignments.newPrimaryApprovalChainAssignment("code-70", "label-880");
        assertEquals(PrimaryApprovalChainAssignmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PrimaryApprovalChainAssignment item = PrimaryApprovalChainAssignments.newPrimaryApprovalChainAssignment("code-70", "label-880");
        try {
            item.moveTo(PrimaryApprovalChainAssignmentStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryApprovalChainAssignmentStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PrimaryApprovalChainAssignment item = PrimaryApprovalChainAssignments.newPrimaryApprovalChainAssignment("code-70", "label-880");
        item.setStatus(PrimaryApprovalChainAssignmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryApprovalChainAssignmentStatus.OPEN), "move");
    }
}
