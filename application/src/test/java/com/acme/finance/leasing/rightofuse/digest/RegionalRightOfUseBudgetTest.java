package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalRightOfUseBudgetTest {
    @Test
    void startsInPlanned() {
        RegionalRightOfUseBudget item = RegionalRightOfUseBudgets.newRegionalRightOfUseBudget("code-78", "name-831");
        assertEquals(RegionalRightOfUseBudgetStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        RegionalRightOfUseBudget item = RegionalRightOfUseBudgets.newRegionalRightOfUseBudget("code-78", "name-831");
        try {
            item.moveTo(RegionalRightOfUseBudgetStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalRightOfUseBudgetStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RegionalRightOfUseBudget item = RegionalRightOfUseBudgets.newRegionalRightOfUseBudget("code-78", "name-831");
        item.setStatus(RegionalRightOfUseBudgetStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalRightOfUseBudgetStatus.PLANNED), "move");
    }
}
