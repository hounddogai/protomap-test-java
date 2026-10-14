package com.acme.finance.cashmgmt.forecast.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastManifestStore store = ForecastManifestStores.newMemoryForecastManifestStore();
        ForecastManifest item = ForecastManifests.newForecastManifest("code-238", "name-953");
        store.save(item);
        ForecastManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
