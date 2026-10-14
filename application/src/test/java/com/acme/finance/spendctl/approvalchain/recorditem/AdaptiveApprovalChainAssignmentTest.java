package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveApprovalChainAssignmentTest {
    @Test
    void startsInRequested() {
        AdaptiveApprovalChainAssignment item = AdaptiveApprovalChainAssignments.newAdaptiveApprovalChainAssignment("code-130", "name-42");
        assertEquals(AdaptiveApprovalChainAssignmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        AdaptiveApprovalChainAssignment item = AdaptiveApprovalChainAssignments.newAdaptiveApprovalChainAssignment("code-130", "name-42");
        try {
            item.moveTo(AdaptiveApprovalChainAssignmentStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveApprovalChainAssignmentStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AdaptiveApprovalChainAssignment item = AdaptiveApprovalChainAssignments.newAdaptiveApprovalChainAssignment("code-130", "name-42");
        item.setStatus(AdaptiveApprovalChainAssignmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveApprovalChainAssignmentStatus.REQUESTED), "move");
    }
}
