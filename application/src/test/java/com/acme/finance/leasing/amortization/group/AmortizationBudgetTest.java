package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationBudgetTest {
    @Test
    void startsInProposed() {
        AmortizationBudget item = AmortizationBudgets.newAmortizationBudget("code-22", "name-54");
        assertEquals(AmortizationBudgetStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        AmortizationBudget item = AmortizationBudgets.newAmortizationBudget("code-22", "name-54");
        try {
            item.moveTo(AmortizationBudgetStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationBudgetStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AmortizationBudget item = AmortizationBudgets.newAmortizationBudget("code-22", "name-54");
        item.setStatus(AmortizationBudgetStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationBudgetStatus.PROPOSED), "move");
    }
}
