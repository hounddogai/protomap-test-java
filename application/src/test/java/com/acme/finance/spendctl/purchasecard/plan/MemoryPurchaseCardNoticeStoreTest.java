package com.acme.finance.spendctl.purchasecard.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPurchaseCardNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        PurchaseCardNoticeStore store = PurchaseCardNoticeStores.newMemoryPurchaseCardNoticeStore();
        PurchaseCardNotice item = PurchaseCardNotices.newPurchaseCardNotice("code-852", "title-232");
        store.save(item);
        PurchaseCardNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
