package com.acme.finance.spendctl.receipt.receiptallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictReceiptExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictReceiptExceptionStore store = StrictReceiptExceptionStores.newMemoryStrictReceiptExceptionStore();
        StrictReceiptException item = StrictReceiptExceptions.newStrictReceiptException("code-344", "name-80");
        store.save(item);
        StrictReceiptException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
