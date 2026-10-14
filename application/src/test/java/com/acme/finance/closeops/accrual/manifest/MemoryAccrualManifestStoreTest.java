package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualManifestStore store = AccrualManifestStores.newMemoryAccrualManifestStore();
        AccrualManifest item = AccrualManifests.newAccrualManifest("code-78", "title-774");
        store.save(item);
        AccrualManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
