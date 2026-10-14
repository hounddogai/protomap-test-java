package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptBatchStore store = ReceiptBatchStores.newMemoryReceiptBatchStore();
        ReceiptBatch item = ReceiptBatches.newReceiptBatch("code-355", "title-360");
        store.save(item);
        ReceiptBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
