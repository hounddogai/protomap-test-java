package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptDigestStore store = ReceiptDigestStores.newMemoryReceiptDigestStore();
        ReceiptDigest item = ReceiptDigests.newReceiptDigest("code-738", "label-578");
        store.save(item);
        ReceiptDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
