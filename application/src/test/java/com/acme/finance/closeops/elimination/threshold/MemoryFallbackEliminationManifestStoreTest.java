package com.acme.finance.closeops.elimination.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackEliminationManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackEliminationManifestStore store = FallbackEliminationManifestStores.newMemoryFallbackEliminationManifestStore();
        FallbackEliminationManifest item = FallbackEliminationManifests.newFallbackEliminationManifest("code-639", "name-150");
        store.save(item);
        FallbackEliminationManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
