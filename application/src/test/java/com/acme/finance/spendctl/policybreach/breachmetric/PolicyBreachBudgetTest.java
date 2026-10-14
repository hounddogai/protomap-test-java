package com.acme.finance.spendctl.policybreach.breachmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachBudgetTest {
    @Test
    void startsInRequested() {
        PolicyBreachBudget item = PolicyBreachBudgets.newPolicyBreachBudget("code-316", "name-241");
        assertEquals(PolicyBreachBudgetStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        PolicyBreachBudget item = PolicyBreachBudgets.newPolicyBreachBudget("code-316", "name-241");
        try {
            item.moveTo(PolicyBreachBudgetStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachBudgetStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PolicyBreachBudget item = PolicyBreachBudgets.newPolicyBreachBudget("code-316", "name-241");
        item.setStatus(PolicyBreachBudgetStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachBudgetStatus.REQUESTED), "move");
    }
}
