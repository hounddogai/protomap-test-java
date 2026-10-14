package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptRecordStore store = ReceiptRecordStores.newMemoryReceiptRecordStore();
        ReceiptRecord item = ReceiptRecords.newReceiptRecord("code-664", "label-610");
        store.save(item);
        ReceiptRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
