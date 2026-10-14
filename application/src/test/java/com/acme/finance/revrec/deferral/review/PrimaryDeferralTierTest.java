package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryDeferralTierTest {
    @Test
    void startsInDraft() {
        PrimaryDeferralTier item = PrimaryDeferralTiers.newPrimaryDeferralTier("code-111", "label-145");
        assertEquals(PrimaryDeferralTierStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        PrimaryDeferralTier item = PrimaryDeferralTiers.newPrimaryDeferralTier("code-111", "label-145");
        try {
            item.moveTo(PrimaryDeferralTierStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryDeferralTierStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PrimaryDeferralTier item = PrimaryDeferralTiers.newPrimaryDeferralTier("code-111", "label-145");
        item.setStatus(PrimaryDeferralTierStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryDeferralTierStatus.DRAFT), "move");
    }
}
