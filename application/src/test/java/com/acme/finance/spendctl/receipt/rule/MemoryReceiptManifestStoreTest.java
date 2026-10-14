package com.acme.finance.spendctl.receipt.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptManifestStore store = ReceiptManifestStores.newMemoryReceiptManifestStore();
        ReceiptManifest item = ReceiptManifests.newReceiptManifest("code-777", "name-788");
        store.save(item);
        ReceiptManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
