package com.acme.finance.spendctl.receipt.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingReceiptBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingReceiptBatchStore store = PendingReceiptBatchStores.newMemoryPendingReceiptBatchStore();
        PendingReceiptBatch item = PendingReceiptBatches.newPendingReceiptBatch("code-712", "name-664");
        store.save(item);
        PendingReceiptBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
