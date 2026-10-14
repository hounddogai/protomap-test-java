package com.acme.finance.leasing.lease.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseBudgetTest {
    @Test
    void startsInIdle() {
        LeaseBudget item = LeaseBudgets.newLeaseBudget("code-855", "title-174");
        assertEquals(LeaseBudgetStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        LeaseBudget item = LeaseBudgets.newLeaseBudget("code-855", "title-174");
        try {
            item.moveTo(LeaseBudgetStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseBudgetStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LeaseBudget item = LeaseBudgets.newLeaseBudget("code-855", "title-174");
        item.setStatus(LeaseBudgetStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseBudgetStatus.IDLE), "move");
    }
}
