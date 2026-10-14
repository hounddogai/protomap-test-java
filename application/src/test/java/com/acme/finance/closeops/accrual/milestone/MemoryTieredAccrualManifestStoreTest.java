package com.acme.finance.closeops.accrual.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredAccrualManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredAccrualManifestStore store = TieredAccrualManifestStores.newMemoryTieredAccrualManifestStore();
        TieredAccrualManifest item = TieredAccrualManifests.newTieredAccrualManifest("code-92", "name-889");
        store.save(item);
        TieredAccrualManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
