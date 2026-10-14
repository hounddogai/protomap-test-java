package com.acme.finance.spendctl.receipt.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptEntryStore store = ReceiptEntryStores.newMemoryReceiptEntryStore();
        ReceiptEntry item = ReceiptEntries.newReceiptEntry("code-290", "name-461");
        store.save(item);
        ReceiptEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
