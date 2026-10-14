package com.acme.finance.investor.distribution.distributionsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientDistributionManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientDistributionManifestStore store = LenientDistributionManifestStores.newMemoryLenientDistributionManifestStore();
        LenientDistributionManifest item = LenientDistributionManifests.newLenientDistributionManifest("code-689", "title-617");
        store.save(item);
        LenientDistributionManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
