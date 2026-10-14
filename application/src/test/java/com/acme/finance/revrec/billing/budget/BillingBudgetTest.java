package com.acme.finance.revrec.billing.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingBudgetTest {
    @Test
    void startsInRequested() {
        BillingBudget item = BillingBudgets.newBillingBudget("code-526", "title-760");
        assertEquals(BillingBudgetStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        BillingBudget item = BillingBudgets.newBillingBudget("code-526", "title-760");
        try {
            item.moveTo(BillingBudgetStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingBudgetStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BillingBudget item = BillingBudgets.newBillingBudget("code-526", "title-760");
        item.setStatus(BillingBudgetStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingBudgetStatus.REQUESTED), "move");
    }
}
