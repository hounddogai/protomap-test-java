package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralAdjustmentTest {
    @Test
    void startsInIdle() {
        DeferralAdjustment item = DeferralAdjustments.newDeferralAdjustment("code-104", "title-505");
        assertEquals(DeferralAdjustmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        DeferralAdjustment item = DeferralAdjustments.newDeferralAdjustment("code-104", "title-505");
        try {
            item.moveTo(DeferralAdjustmentStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralAdjustmentStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        DeferralAdjustment item = DeferralAdjustments.newDeferralAdjustment("code-104", "title-505");
        item.setStatus(DeferralAdjustmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralAdjustmentStatus.IDLE), "move");
    }
}
