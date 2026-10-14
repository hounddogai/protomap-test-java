package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedPurchaseCardTierStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedPurchaseCardTierStore store = WeightedPurchaseCardTierStores.newMemoryWeightedPurchaseCardTierStore();
        WeightedPurchaseCardTier item = WeightedPurchaseCardTiers.newWeightedPurchaseCardTier("code-885", "name-354");
        store.save(item);
        WeightedPurchaseCardTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
