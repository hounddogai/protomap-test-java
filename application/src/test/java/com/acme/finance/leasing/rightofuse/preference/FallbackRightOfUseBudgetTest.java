package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackRightOfUseBudgetTest {
    @Test
    void startsInPlanned() {
        FallbackRightOfUseBudget item = FallbackRightOfUseBudgets.newFallbackRightOfUseBudget("code-267", "label-719");
        assertEquals(FallbackRightOfUseBudgetStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        FallbackRightOfUseBudget item = FallbackRightOfUseBudgets.newFallbackRightOfUseBudget("code-267", "label-719");
        try {
            item.moveTo(FallbackRightOfUseBudgetStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackRightOfUseBudgetStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FallbackRightOfUseBudget item = FallbackRightOfUseBudgets.newFallbackRightOfUseBudget("code-267", "label-719");
        item.setStatus(FallbackRightOfUseBudgetStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackRightOfUseBudgetStatus.PLANNED), "move");
    }
}
