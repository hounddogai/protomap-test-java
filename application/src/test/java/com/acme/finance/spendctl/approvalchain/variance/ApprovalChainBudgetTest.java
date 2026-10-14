package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainBudgetTest {
    @Test
    void startsInRequested() {
        ApprovalChainBudget item = ApprovalChainBudgets.newApprovalChainBudget("code-43", "title-270");
        assertEquals(ApprovalChainBudgetStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ApprovalChainBudget item = ApprovalChainBudgets.newApprovalChainBudget("code-43", "title-270");
        try {
            item.moveTo(ApprovalChainBudgetStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainBudgetStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ApprovalChainBudget item = ApprovalChainBudgets.newApprovalChainBudget("code-43", "title-270");
        item.setStatus(ApprovalChainBudgetStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainBudgetStatus.REQUESTED), "move");
    }
}
