package com.acme.finance.leasing.lease.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalLeaseBudgetTest {
    @Test
    void startsInNew() {
        GlobalLeaseBudget item = GlobalLeaseBudgets.newGlobalLeaseBudget("code-558", "label-569");
        assertEquals(GlobalLeaseBudgetStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        GlobalLeaseBudget item = GlobalLeaseBudgets.newGlobalLeaseBudget("code-558", "label-569");
        try {
            item.moveTo(GlobalLeaseBudgetStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalLeaseBudgetStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        GlobalLeaseBudget item = GlobalLeaseBudgets.newGlobalLeaseBudget("code-558", "label-569");
        item.setStatus(GlobalLeaseBudgetStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalLeaseBudgetStatus.NEW), "move");
    }
}
