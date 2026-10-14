package com.acme.finance.credit.creditline.linegroup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineBudgetTest {
    @Test
    void startsInProposed() {
        CreditLineBudget item = CreditLineBudgets.newCreditLineBudget("code-527", "title-115");
        assertEquals(CreditLineBudgetStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        CreditLineBudget item = CreditLineBudgets.newCreditLineBudget("code-527", "title-115");
        try {
            item.moveTo(CreditLineBudgetStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineBudgetStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        CreditLineBudget item = CreditLineBudgets.newCreditLineBudget("code-527", "title-115");
        item.setStatus(CreditLineBudgetStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineBudgetStatus.PROPOSED), "move");
    }
}
