package com.acme.finance.spendctl.approvalchain.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainPlanTest {
    @Test
    void startsInDraft() {
        ApprovalChainPlan item = ApprovalChainPlans.newApprovalChainPlan("code-925", "title-985");
        assertEquals(ApprovalChainPlanStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        ApprovalChainPlan item = ApprovalChainPlans.newApprovalChainPlan("code-925", "title-985");
        try {
            item.moveTo(ApprovalChainPlanStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainPlanStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ApprovalChainPlan item = ApprovalChainPlans.newApprovalChainPlan("code-925", "title-985");
        item.setStatus(ApprovalChainPlanStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainPlanStatus.DRAFT), "move");
    }
}
