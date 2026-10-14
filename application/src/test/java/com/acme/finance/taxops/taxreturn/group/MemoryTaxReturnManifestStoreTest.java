package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxReturnManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxReturnManifestStore store = TaxReturnManifestStores.newMemoryTaxReturnManifestStore();
        TaxReturnManifest item = TaxReturnManifests.newTaxReturnManifest("code-871", "name-280");
        store.save(item);
        TaxReturnManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
