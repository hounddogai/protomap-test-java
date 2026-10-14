package com.acme.finance.taxops.filing.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingManifestStore store = FilingManifestStores.newMemoryFilingManifestStore();
        FilingManifest item = FilingManifests.newFilingManifest("code-99", "name-820");
        store.save(item);
        FilingManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
