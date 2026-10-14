package com.acme.finance.spendctl.purchasecard.cardtier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackPurchaseCardTierStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackPurchaseCardTierStore store = FallbackPurchaseCardTierStores.newMemoryFallbackPurchaseCardTierStore();
        FallbackPurchaseCardTier item = FallbackPurchaseCardTiers.newFallbackPurchaseCardTier("code-214", "label-352");
        store.save(item);
        FallbackPurchaseCardTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
