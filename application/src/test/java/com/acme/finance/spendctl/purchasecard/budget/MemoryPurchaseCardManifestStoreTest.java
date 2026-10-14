package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPurchaseCardManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        PurchaseCardManifestStore store = PurchaseCardManifestStores.newMemoryPurchaseCardManifestStore();
        PurchaseCardManifest item = PurchaseCardManifests.newPurchaseCardManifest("code-832", "label-486");
        store.save(item);
        PurchaseCardManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
