package com.acme.finance.spendctl.purchasecard.cardquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPurchaseCardTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        PurchaseCardTargetStore store = PurchaseCardTargetStores.newMemoryPurchaseCardTargetStore();
        PurchaseCardTarget item = PurchaseCardTargets.newPurchaseCardTarget("code-350", "title-598");
        store.save(item);
        PurchaseCardTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
