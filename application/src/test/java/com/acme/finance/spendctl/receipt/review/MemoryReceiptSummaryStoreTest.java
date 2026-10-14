package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptSummaryStore store = ReceiptSummaryStores.newMemoryReceiptSummaryStore();
        ReceiptSummary item = ReceiptSummaries.newReceiptSummary("code-876", "name-90");
        store.save(item);
        ReceiptSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
