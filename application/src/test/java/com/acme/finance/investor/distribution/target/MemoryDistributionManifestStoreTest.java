package com.acme.finance.investor.distribution.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionManifestStore store = DistributionManifestStores.newMemoryDistributionManifestStore();
        DistributionManifest item = DistributionManifests.newDistributionManifest("code-136", "title-957");
        store.save(item);
        DistributionManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
