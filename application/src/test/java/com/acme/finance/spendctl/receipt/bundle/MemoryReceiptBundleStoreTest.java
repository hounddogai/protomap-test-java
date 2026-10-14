package com.acme.finance.spendctl.receipt.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptBundleStore store = ReceiptBundleStores.newMemoryReceiptBundleStore();
        ReceiptBundle item = ReceiptBundles.newReceiptBundle("code-486", "label-767");
        store.save(item);
        ReceiptBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
