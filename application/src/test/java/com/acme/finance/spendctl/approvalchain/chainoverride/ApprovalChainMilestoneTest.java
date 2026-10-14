package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainMilestoneTest {
    @Test
    void startsInDraft() {
        ApprovalChainMilestone item = ApprovalChainMilestones.newApprovalChainMilestone("code-514", "label-983");
        assertEquals(ApprovalChainMilestoneStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        ApprovalChainMilestone item = ApprovalChainMilestones.newApprovalChainMilestone("code-514", "label-983");
        try {
            item.moveTo(ApprovalChainMilestoneStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainMilestoneStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ApprovalChainMilestone item = ApprovalChainMilestones.newApprovalChainMilestone("code-514", "label-983");
        item.setStatus(ApprovalChainMilestoneStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainMilestoneStatus.DRAFT), "move");
    }
}
