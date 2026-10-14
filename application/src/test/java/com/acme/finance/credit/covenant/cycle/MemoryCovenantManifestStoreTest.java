package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantManifestStore store = CovenantManifestStores.newMemoryCovenantManifestStore();
        CovenantManifest item = CovenantManifests.newCovenantManifest("code-922", "name-191");
        store.save(item);
        CovenantManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
