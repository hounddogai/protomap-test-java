package com.acme.finance.revrec.deferral.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralBundleTest {
    @Test
    void startsInDraft() {
        DeferralBundle item = DeferralBundles.newDeferralBundle("code-45", "label-215");
        assertEquals(DeferralBundleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        DeferralBundle item = DeferralBundles.newDeferralBundle("code-45", "label-215");
        try {
            item.moveTo(DeferralBundleStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralBundleStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        DeferralBundle item = DeferralBundles.newDeferralBundle("code-45", "label-215");
        item.setStatus(DeferralBundleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralBundleStatus.DRAFT), "move");
    }
}
