package com.acme.finance.spendctl.receipt.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptCheckpointStore store = ReceiptCheckpointStores.newMemoryReceiptCheckpointStore();
        ReceiptCheckpoint item = ReceiptCheckpoints.newReceiptCheckpoint("code-124", "title-859");
        store.save(item);
        ReceiptCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
