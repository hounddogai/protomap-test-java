package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPurchaseCardBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        PurchaseCardBundleStore store = PurchaseCardBundleStores.newMemoryPurchaseCardBundleStore();
        PurchaseCardBundle item = PurchaseCardBundles.newPurchaseCardBundle("code-635", "title-238");
        store.save(item);
        PurchaseCardBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
