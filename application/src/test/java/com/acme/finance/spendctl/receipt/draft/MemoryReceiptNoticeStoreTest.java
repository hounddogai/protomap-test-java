package com.acme.finance.spendctl.receipt.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptNoticeStore store = ReceiptNoticeStores.newMemoryReceiptNoticeStore();
        ReceiptNotice item = ReceiptNotices.newReceiptNotice("code-879", "name-273");
        store.save(item);
        ReceiptNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
