package com.acme.finance.leasing.rightofuse.usetier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseBudgetTest {
    @Test
    void startsInCreated() {
        RightOfUseBudget item = RightOfUseBudgets.newRightOfUseBudget("code-737", "title-256");
        assertEquals(RightOfUseBudgetStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        RightOfUseBudget item = RightOfUseBudgets.newRightOfUseBudget("code-737", "title-256");
        try {
            item.moveTo(RightOfUseBudgetStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseBudgetStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RightOfUseBudget item = RightOfUseBudgets.newRightOfUseBudget("code-737", "title-256");
        item.setStatus(RightOfUseBudgetStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseBudgetStatus.CREATED), "move");
    }
}
