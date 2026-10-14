package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVarianceManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        VarianceManifestStore store = VarianceManifestStores.newMemoryVarianceManifestStore();
        VarianceManifest item = VarianceManifests.newVarianceManifest("code-241", "label-851");
        store.save(item);
        VarianceManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
