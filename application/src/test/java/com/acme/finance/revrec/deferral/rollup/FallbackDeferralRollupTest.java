package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackDeferralRollupTest {
    @Test
    void startsInIdle() {
        FallbackDeferralRollup item = FallbackDeferralRollups.newFallbackDeferralRollup("code-577", "title-565");
        assertEquals(FallbackDeferralRollupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        FallbackDeferralRollup item = FallbackDeferralRollups.newFallbackDeferralRollup("code-577", "title-565");
        try {
            item.moveTo(FallbackDeferralRollupStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackDeferralRollupStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        FallbackDeferralRollup item = FallbackDeferralRollups.newFallbackDeferralRollup("code-577", "title-565");
        item.setStatus(FallbackDeferralRollupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackDeferralRollupStatus.IDLE), "move");
    }
}
