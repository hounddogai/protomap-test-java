package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveReceiptNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveReceiptNoticeStore store = AdaptiveReceiptNoticeStores.newMemoryAdaptiveReceiptNoticeStore();
        AdaptiveReceiptNotice item = AdaptiveReceiptNotices.newAdaptiveReceiptNotice("code-422", "name-99");
        store.save(item);
        AdaptiveReceiptNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
