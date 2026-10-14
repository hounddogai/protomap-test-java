package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackDeferralOverrideTest {
    @Test
    void startsInIdle() {
        FallbackDeferralOverride item = FallbackDeferralOverrides.newFallbackDeferralOverride("code-749", "name-309");
        assertEquals(FallbackDeferralOverrideStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        FallbackDeferralOverride item = FallbackDeferralOverrides.newFallbackDeferralOverride("code-749", "name-309");
        try {
            item.moveTo(FallbackDeferralOverrideStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackDeferralOverrideStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        FallbackDeferralOverride item = FallbackDeferralOverrides.newFallbackDeferralOverride("code-749", "name-309");
        item.setStatus(FallbackDeferralOverrideStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackDeferralOverrideStatus.IDLE), "move");
    }
}
