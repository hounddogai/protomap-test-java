package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientExposureManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientExposureManifestStore store = LenientExposureManifestStores.newMemoryLenientExposureManifestStore();
        LenientExposureManifest item = LenientExposureManifests.newLenientExposureManifest("code-175", "name-980");
        store.save(item);
        LenientExposureManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
