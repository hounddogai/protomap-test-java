package com.acme.finance.cashmgmt.cashposition.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionWindowTest {
    @Test
    void startsInPlanned() {
        CashPositionWindow item = CashPositionWindows.newCashPositionWindow("code-65", "name-883");
        assertEquals(CashPositionWindowStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        CashPositionWindow item = CashPositionWindows.newCashPositionWindow("code-65", "name-883");
        try {
            item.moveTo(CashPositionWindowStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionWindowStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        CashPositionWindow item = CashPositionWindows.newCashPositionWindow("code-65", "name-883");
        item.setStatus(CashPositionWindowStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionWindowStatus.PLANNED), "move");
    }
}
