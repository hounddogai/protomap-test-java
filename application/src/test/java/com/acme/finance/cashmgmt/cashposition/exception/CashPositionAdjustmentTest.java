package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionAdjustmentTest {
    @Test
    void startsInOpen() {
        CashPositionAdjustment item = CashPositionAdjustments.newCashPositionAdjustment("code-248", "label-43");
        assertEquals(CashPositionAdjustmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        CashPositionAdjustment item = CashPositionAdjustments.newCashPositionAdjustment("code-248", "label-43");
        try {
            item.moveTo(CashPositionAdjustmentStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionAdjustmentStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CashPositionAdjustment item = CashPositionAdjustments.newCashPositionAdjustment("code-248", "label-43");
        item.setStatus(CashPositionAdjustmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionAdjustmentStatus.OPEN), "move");
    }
}
