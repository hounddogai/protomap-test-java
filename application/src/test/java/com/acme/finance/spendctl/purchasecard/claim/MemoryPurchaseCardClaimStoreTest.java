package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPurchaseCardClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        PurchaseCardClaimStore store = PurchaseCardClaimStores.newMemoryPurchaseCardClaimStore();
        PurchaseCardClaim item = PurchaseCardClaims.newPurchaseCardClaim("code-987", "title-776");
        store.save(item);
        PurchaseCardClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
