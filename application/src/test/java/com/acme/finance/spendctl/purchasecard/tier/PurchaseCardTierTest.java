package com.acme.finance.spendctl.purchasecard.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardTierTest {
    @Test
    void startsInCreated() {
        PurchaseCardTier item = PurchaseCardTiers.newPurchaseCardTier("code-480", "title-517");
        assertEquals(PurchaseCardTierStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        PurchaseCardTier item = PurchaseCardTiers.newPurchaseCardTier("code-480", "title-517");
        try {
            item.moveTo(PurchaseCardTierStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardTierStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PurchaseCardTier item = PurchaseCardTiers.newPurchaseCardTier("code-480", "title-517");
        item.setStatus(PurchaseCardTierStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardTierStatus.CREATED), "move");
    }
}
