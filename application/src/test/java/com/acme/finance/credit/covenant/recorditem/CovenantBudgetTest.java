package com.acme.finance.credit.covenant.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantBudgetTest {
    @Test
    void startsInIdle() {
        CovenantBudget item = CovenantBudgets.newCovenantBudget("code-655", "title-723");
        assertEquals(CovenantBudgetStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        CovenantBudget item = CovenantBudgets.newCovenantBudget("code-655", "title-723");
        try {
            item.moveTo(CovenantBudgetStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantBudgetStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CovenantBudget item = CovenantBudgets.newCovenantBudget("code-655", "title-723");
        item.setStatus(CovenantBudgetStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantBudgetStatus.IDLE), "move");
    }
}
