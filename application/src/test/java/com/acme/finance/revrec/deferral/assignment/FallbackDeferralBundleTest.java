package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackDeferralBundleTest {
    @Test
    void startsInNew() {
        FallbackDeferralBundle item = FallbackDeferralBundles.newFallbackDeferralBundle("code-630", "title-708");
        assertEquals(FallbackDeferralBundleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        FallbackDeferralBundle item = FallbackDeferralBundles.newFallbackDeferralBundle("code-630", "title-708");
        try {
            item.moveTo(FallbackDeferralBundleStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackDeferralBundleStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FallbackDeferralBundle item = FallbackDeferralBundles.newFallbackDeferralBundle("code-630", "title-708");
        item.setStatus(FallbackDeferralBundleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackDeferralBundleStatus.NEW), "move");
    }
}
