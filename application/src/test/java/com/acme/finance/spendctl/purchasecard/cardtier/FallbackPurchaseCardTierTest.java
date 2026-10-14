package com.acme.finance.spendctl.purchasecard.cardtier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackPurchaseCardTierTest {
    @Test
    void startsInRequested() {
        FallbackPurchaseCardTier item = FallbackPurchaseCardTiers.newFallbackPurchaseCardTier("code-214", "label-352");
        assertEquals(FallbackPurchaseCardTierStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        FallbackPurchaseCardTier item = FallbackPurchaseCardTiers.newFallbackPurchaseCardTier("code-214", "label-352");
        try {
            item.moveTo(FallbackPurchaseCardTierStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackPurchaseCardTierStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FallbackPurchaseCardTier item = FallbackPurchaseCardTiers.newFallbackPurchaseCardTier("code-214", "label-352");
        item.setStatus(FallbackPurchaseCardTierStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackPurchaseCardTierStatus.REQUESTED), "move");
    }
}
