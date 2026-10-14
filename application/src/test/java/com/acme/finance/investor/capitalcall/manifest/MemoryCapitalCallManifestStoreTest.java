package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCapitalCallManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        CapitalCallManifestStore store = CapitalCallManifestStores.newMemoryCapitalCallManifestStore();
        CapitalCallManifest item = CapitalCallManifests.newCapitalCallManifest("code-248", "name-998");
        store.save(item);
        CapitalCallManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
