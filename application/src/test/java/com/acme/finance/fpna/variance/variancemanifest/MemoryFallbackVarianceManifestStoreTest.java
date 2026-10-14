package com.acme.finance.fpna.variance.variancemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackVarianceManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackVarianceManifestStore store = FallbackVarianceManifestStores.newMemoryFallbackVarianceManifestStore();
        FallbackVarianceManifest item = FallbackVarianceManifests.newFallbackVarianceManifest("code-440", "title-301");
        store.save(item);
        FallbackVarianceManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
