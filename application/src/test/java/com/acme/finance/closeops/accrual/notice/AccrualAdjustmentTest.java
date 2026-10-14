package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualAdjustmentTest {
    @Test
    void startsInPlanned() {
        AccrualAdjustment item = AccrualAdjustments.newAccrualAdjustment("code-579", "name-241");
        assertEquals(AccrualAdjustmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        AccrualAdjustment item = AccrualAdjustments.newAccrualAdjustment("code-579", "name-241");
        try {
            item.moveTo(AccrualAdjustmentStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AccrualAdjustmentStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AccrualAdjustment item = AccrualAdjustments.newAccrualAdjustment("code-579", "name-241");
        item.setStatus(AccrualAdjustmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AccrualAdjustmentStatus.PLANNED), "move");
    }
}
