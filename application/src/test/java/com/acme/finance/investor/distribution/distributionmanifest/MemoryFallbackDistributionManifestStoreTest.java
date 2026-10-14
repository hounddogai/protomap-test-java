package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackDistributionManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackDistributionManifestStore store = FallbackDistributionManifestStores.newMemoryFallbackDistributionManifestStore();
        FallbackDistributionManifest item = FallbackDistributionManifests.newFallbackDistributionManifest("code-171", "name-838");
        store.save(item);
        FallbackDistributionManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
