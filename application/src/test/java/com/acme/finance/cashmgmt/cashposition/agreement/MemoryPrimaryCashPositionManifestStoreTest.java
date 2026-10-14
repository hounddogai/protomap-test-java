package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryCashPositionManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryCashPositionManifestStore store = PrimaryCashPositionManifestStores.newMemoryPrimaryCashPositionManifestStore();
        PrimaryCashPositionManifest item = PrimaryCashPositionManifests.newPrimaryCashPositionManifest("code-796", "name-934");
        store.save(item);
        PrimaryCashPositionManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
