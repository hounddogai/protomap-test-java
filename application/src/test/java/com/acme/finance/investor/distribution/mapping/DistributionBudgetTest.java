package com.acme.finance.investor.distribution.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DistributionBudgetTest {
    @Test
    void startsInProposed() {
        DistributionBudget item = DistributionBudgets.newDistributionBudget("code-460", "name-54");
        assertEquals(DistributionBudgetStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        DistributionBudget item = DistributionBudgets.newDistributionBudget("code-460", "name-54");
        try {
            item.moveTo(DistributionBudgetStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DistributionBudgetStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DistributionBudget item = DistributionBudgets.newDistributionBudget("code-460", "name-54");
        item.setStatus(DistributionBudgetStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DistributionBudgetStatus.PROPOSED), "move");
    }
}
