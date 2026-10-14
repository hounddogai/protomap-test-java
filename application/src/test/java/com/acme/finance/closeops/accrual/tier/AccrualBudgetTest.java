package com.acme.finance.closeops.accrual.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualBudgetTest {
    @Test
    void startsInIdle() {
        AccrualBudget item = AccrualBudgets.newAccrualBudget("code-674", "label-687");
        assertEquals(AccrualBudgetStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        AccrualBudget item = AccrualBudgets.newAccrualBudget("code-674", "label-687");
        try {
            item.moveTo(AccrualBudgetStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualBudgetStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        AccrualBudget item = AccrualBudgets.newAccrualBudget("code-674", "label-687");
        item.setStatus(AccrualBudgetStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualBudgetStatus.IDLE), "move");
    }
}
