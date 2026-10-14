package com.acme.finance.spendctl.purchasecard.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPurchaseCardEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        PurchaseCardEntryStore store = PurchaseCardEntryStores.newMemoryPurchaseCardEntryStore();
        PurchaseCardEntry item = PurchaseCardEntries.newPurchaseCardEntry("code-572", "title-810");
        store.save(item);
        PurchaseCardEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
