package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralBudgetTest {
    @Test
    void startsInProposed() {
        DeferralBudget item = DeferralBudgets.newDeferralBudget("code-460", "title-107");
        assertEquals(DeferralBudgetStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        DeferralBudget item = DeferralBudgets.newDeferralBudget("code-460", "title-107");
        try {
            item.moveTo(DeferralBudgetStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralBudgetStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DeferralBudget item = DeferralBudgets.newDeferralBudget("code-460", "title-107");
        item.setStatus(DeferralBudgetStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralBudgetStatus.PROPOSED), "move");
    }
}
