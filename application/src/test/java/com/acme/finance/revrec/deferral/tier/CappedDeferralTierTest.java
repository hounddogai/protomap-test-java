package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedDeferralTierTest {
    @Test
    void startsInRequested() {
        CappedDeferralTier item = CappedDeferralTiers.newCappedDeferralTier("code-580", "label-455");
        assertEquals(CappedDeferralTierStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        CappedDeferralTier item = CappedDeferralTiers.newCappedDeferralTier("code-580", "label-455");
        try {
            item.moveTo(CappedDeferralTierStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedDeferralTierStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CappedDeferralTier item = CappedDeferralTiers.newCappedDeferralTier("code-580", "label-455");
        item.setStatus(CappedDeferralTierStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedDeferralTierStatus.REQUESTED), "move");
    }
}
