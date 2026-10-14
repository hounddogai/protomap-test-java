package com.acme.finance.investor.distribution.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalDistributionManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalDistributionManifestStore store = RegionalDistributionManifestStores.newMemoryRegionalDistributionManifestStore();
        RegionalDistributionManifest item = RegionalDistributionManifests.newRegionalDistributionManifest("code-964", "title-934");
        store.save(item);
        RegionalDistributionManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
