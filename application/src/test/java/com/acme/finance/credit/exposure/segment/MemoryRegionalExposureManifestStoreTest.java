package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalExposureManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalExposureManifestStore store = RegionalExposureManifestStores.newMemoryRegionalExposureManifestStore();
        RegionalExposureManifest item = RegionalExposureManifests.newRegionalExposureManifest("code-835", "label-675");
        store.save(item);
        RegionalExposureManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
