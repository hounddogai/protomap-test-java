package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualVarianceManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualVarianceManifestStore store = ManualVarianceManifestStores.newMemoryManualVarianceManifestStore();
        ManualVarianceManifest item = ManualVarianceManifests.newManualVarianceManifest("code-420", "name-519");
        store.save(item);
        ManualVarianceManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
