package com.acme.finance.spendctl.purchasecard.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPurchaseCardAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        PurchaseCardAdjustmentStore store = PurchaseCardAdjustmentStores.newMemoryPurchaseCardAdjustmentStore();
        PurchaseCardAdjustment item = PurchaseCardAdjustments.newPurchaseCardAdjustment("code-476", "name-97");
        store.save(item);
        PurchaseCardAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
