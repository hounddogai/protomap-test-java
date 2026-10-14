package com.acme.finance.leasing.rightofuse.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredRightOfUseBudgetTest {
    @Test
    void startsInCreated() {
        TieredRightOfUseBudget item = TieredRightOfUseBudgets.newTieredRightOfUseBudget("code-905", "title-982");
        assertEquals(TieredRightOfUseBudgetStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        TieredRightOfUseBudget item = TieredRightOfUseBudgets.newTieredRightOfUseBudget("code-905", "title-982");
        try {
            item.moveTo(TieredRightOfUseBudgetStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredRightOfUseBudgetStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TieredRightOfUseBudget item = TieredRightOfUseBudgets.newTieredRightOfUseBudget("code-905", "title-982");
        item.setStatus(TieredRightOfUseBudgetStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredRightOfUseBudgetStatus.CREATED), "move");
    }
}
