package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryReceiptManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryReceiptManifestStore store = PrimaryReceiptManifestStores.newMemoryPrimaryReceiptManifestStore();
        PrimaryReceiptManifest item = PrimaryReceiptManifests.newPrimaryReceiptManifest("code-624", "label-826");
        store.save(item);
        PrimaryReceiptManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
