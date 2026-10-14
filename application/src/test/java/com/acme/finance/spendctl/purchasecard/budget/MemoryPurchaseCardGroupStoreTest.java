package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPurchaseCardGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        PurchaseCardGroupStore store = PurchaseCardGroupStores.newMemoryPurchaseCardGroupStore();
        PurchaseCardGroup item = PurchaseCardGroups.newPurchaseCardGroup("code-268", "title-407");
        store.save(item);
        PurchaseCardGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
