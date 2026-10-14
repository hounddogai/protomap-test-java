package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPerformanceObligationManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        PerformanceObligationManifestStore store = PerformanceObligationManifestStores.newMemoryPerformanceObligationManifestStore();
        PerformanceObligationManifest item = PerformanceObligationManifests.newPerformanceObligationManifest("code-358", "name-256");
        store.save(item);
        PerformanceObligationManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
