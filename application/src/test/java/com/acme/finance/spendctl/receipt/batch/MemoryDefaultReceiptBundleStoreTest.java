package com.acme.finance.spendctl.receipt.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultReceiptBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultReceiptBundleStore store = DefaultReceiptBundleStores.newMemoryDefaultReceiptBundleStore();
        DefaultReceiptBundle item = DefaultReceiptBundles.newDefaultReceiptBundle("code-258", "title-984");
        store.save(item);
        DefaultReceiptBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
