package com.acme.finance.spendctl.purchasecard.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPurchaseCardTierStoreTest {
    @Test
    void findsWhatItSaved() {
        PurchaseCardTierStore store = PurchaseCardTierStores.newMemoryPurchaseCardTierStore();
        PurchaseCardTier item = PurchaseCardTiers.newPurchaseCardTier("code-480", "title-517");
        store.save(item);
        PurchaseCardTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
