package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedPurchaseCardAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedPurchaseCardAllocationStore store = WeightedPurchaseCardAllocationStores.newMemoryWeightedPurchaseCardAllocationStore();
        WeightedPurchaseCardAllocation item = WeightedPurchaseCardAllocations.newWeightedPurchaseCardAllocation("code-166", "label-620");
        store.save(item);
        WeightedPurchaseCardAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
