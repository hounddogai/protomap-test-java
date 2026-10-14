package com.acme.finance.closeops.reconciliation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReconciliationManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        ReconciliationManifestStore store = ReconciliationManifestStores.newMemoryReconciliationManifestStore();
        ReconciliationManifest item = ReconciliationManifests.newReconciliationManifest("code-371", "title-799");
        store.save(item);
        ReconciliationManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
