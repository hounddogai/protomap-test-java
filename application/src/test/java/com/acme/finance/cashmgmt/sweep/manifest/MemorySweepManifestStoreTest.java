package com.acme.finance.cashmgmt.sweep.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySweepManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        SweepManifestStore store = SweepManifestStores.newMemorySweepManifestStore();
        SweepManifest item = SweepManifests.newSweepManifest("code-448", "title-895");
        store.save(item);
        SweepManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
