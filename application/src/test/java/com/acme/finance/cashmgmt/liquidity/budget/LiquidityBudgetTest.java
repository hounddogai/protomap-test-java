package com.acme.finance.cashmgmt.liquidity.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LiquidityBudgetTest {
    @Test
    void startsInRequested() {
        LiquidityBudget item = LiquidityBudgets.newLiquidityBudget("code-832", "title-130");
        assertEquals(LiquidityBudgetStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        LiquidityBudget item = LiquidityBudgets.newLiquidityBudget("code-832", "title-130");
        try {
            item.moveTo(LiquidityBudgetStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LiquidityBudgetStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LiquidityBudget item = LiquidityBudgets.newLiquidityBudget("code-832", "title-130");
        item.setStatus(LiquidityBudgetStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LiquidityBudgetStatus.REQUESTED), "move");
    }
}
