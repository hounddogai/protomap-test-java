package com.acme.finance.credit.creditline.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultCreditLineBudgetTest {
    @Test
    void startsInOpen() {
        DefaultCreditLineBudget item = DefaultCreditLineBudgets.newDefaultCreditLineBudget("code-438", "name-608");
        assertEquals(DefaultCreditLineBudgetStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        DefaultCreditLineBudget item = DefaultCreditLineBudgets.newDefaultCreditLineBudget("code-438", "name-608");
        try {
            item.moveTo(DefaultCreditLineBudgetStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultCreditLineBudgetStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        DefaultCreditLineBudget item = DefaultCreditLineBudgets.newDefaultCreditLineBudget("code-438", "name-608");
        item.setStatus(DefaultCreditLineBudgetStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultCreditLineBudgetStatus.OPEN), "move");
    }
}
