package com.acme.finance.cashmgmt.sweep.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepBudgetTest {
    @Test
    void startsInRequested() {
        SweepBudget item = SweepBudgets.newSweepBudget("code-140", "name-269");
        assertEquals(SweepBudgetStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        SweepBudget item = SweepBudgets.newSweepBudget("code-140", "name-269");
        try {
            item.moveTo(SweepBudgetStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepBudgetStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        SweepBudget item = SweepBudgets.newSweepBudget("code-140", "name-269");
        item.setStatus(SweepBudgetStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepBudgetStatus.REQUESTED), "move");
    }
}
