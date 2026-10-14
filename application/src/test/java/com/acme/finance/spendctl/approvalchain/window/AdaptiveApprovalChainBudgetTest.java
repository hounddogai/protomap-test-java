package com.acme.finance.spendctl.approvalchain.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveApprovalChainBudgetTest {
    @Test
    void startsInOpen() {
        AdaptiveApprovalChainBudget item = AdaptiveApprovalChainBudgets.newAdaptiveApprovalChainBudget("code-602", "title-645");
        assertEquals(AdaptiveApprovalChainBudgetStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        AdaptiveApprovalChainBudget item = AdaptiveApprovalChainBudgets.newAdaptiveApprovalChainBudget("code-602", "title-645");
        try {
            item.moveTo(AdaptiveApprovalChainBudgetStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveApprovalChainBudgetStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AdaptiveApprovalChainBudget item = AdaptiveApprovalChainBudgets.newAdaptiveApprovalChainBudget("code-602", "title-645");
        item.setStatus(AdaptiveApprovalChainBudgetStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveApprovalChainBudgetStatus.OPEN), "move");
    }
}
