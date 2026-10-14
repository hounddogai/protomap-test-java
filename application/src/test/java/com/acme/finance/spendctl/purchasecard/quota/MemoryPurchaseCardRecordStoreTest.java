package com.acme.finance.spendctl.purchasecard.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPurchaseCardRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        PurchaseCardRecordStore store = PurchaseCardRecordStores.newMemoryPurchaseCardRecordStore();
        PurchaseCardRecord item = PurchaseCardRecords.newPurchaseCardRecord("code-384", "label-520");
        store.save(item);
        PurchaseCardRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
