package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingAccrualManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingAccrualManifestStore store = PendingAccrualManifestStores.newMemoryPendingAccrualManifestStore();
        PendingAccrualManifest item = PendingAccrualManifests.newPendingAccrualManifest("code-857", "title-587");
        store.save(item);
        PendingAccrualManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
