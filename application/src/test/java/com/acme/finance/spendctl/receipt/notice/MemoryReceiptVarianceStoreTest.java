package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptVarianceStore store = ReceiptVarianceStores.newMemoryReceiptVarianceStore();
        ReceiptVariance item = ReceiptVariances.newReceiptVariance("code-844", "label-736");
        store.save(item);
        ReceiptVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
