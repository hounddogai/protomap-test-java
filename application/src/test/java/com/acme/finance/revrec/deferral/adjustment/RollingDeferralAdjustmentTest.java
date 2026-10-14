package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingDeferralAdjustmentTest {
    @Test
    void startsInPlanned() {
        RollingDeferralAdjustment item = RollingDeferralAdjustments.newRollingDeferralAdjustment("code-632", "label-302");
        assertEquals(RollingDeferralAdjustmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        RollingDeferralAdjustment item = RollingDeferralAdjustments.newRollingDeferralAdjustment("code-632", "label-302");
        try {
            item.moveTo(RollingDeferralAdjustmentStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingDeferralAdjustmentStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RollingDeferralAdjustment item = RollingDeferralAdjustments.newRollingDeferralAdjustment("code-632", "label-302");
        item.setStatus(RollingDeferralAdjustmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingDeferralAdjustmentStatus.PLANNED), "move");
    }
}
