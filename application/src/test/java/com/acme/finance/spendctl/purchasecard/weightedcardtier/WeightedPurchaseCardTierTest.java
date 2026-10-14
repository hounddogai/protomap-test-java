package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPurchaseCardTierTest {
    @Test
    void startsInIdle() {
        WeightedPurchaseCardTier item = WeightedPurchaseCardTiers.newWeightedPurchaseCardTier("code-885", "name-354");
        assertEquals(WeightedPurchaseCardTierStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        WeightedPurchaseCardTier item = WeightedPurchaseCardTiers.newWeightedPurchaseCardTier("code-885", "name-354");
        try {
            item.moveTo(WeightedPurchaseCardTierStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedPurchaseCardTierStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        WeightedPurchaseCardTier item = WeightedPurchaseCardTiers.newWeightedPurchaseCardTier("code-885", "name-354");
        item.setStatus(WeightedPurchaseCardTierStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedPurchaseCardTierStatus.IDLE), "move");
    }
}
