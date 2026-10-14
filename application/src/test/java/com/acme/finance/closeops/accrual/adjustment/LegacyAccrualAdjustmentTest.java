package com.acme.finance.closeops.accrual.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyAccrualAdjustmentTest {
    @Test
    void startsInRequested() {
        LegacyAccrualAdjustment item = LegacyAccrualAdjustments.newLegacyAccrualAdjustment("code-879", "title-157");
        assertEquals(LegacyAccrualAdjustmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        LegacyAccrualAdjustment item = LegacyAccrualAdjustments.newLegacyAccrualAdjustment("code-879", "title-157");
        try {
            item.moveTo(LegacyAccrualAdjustmentStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyAccrualAdjustmentStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LegacyAccrualAdjustment item = LegacyAccrualAdjustments.newLegacyAccrualAdjustment("code-879", "title-157");
        item.setStatus(LegacyAccrualAdjustmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyAccrualAdjustmentStatus.REQUESTED), "move");
    }
}
