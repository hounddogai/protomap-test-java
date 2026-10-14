package com.acme.finance.taxops.withholding.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveWithholdingManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveWithholdingManifestStore store = AdaptiveWithholdingManifestStores.newMemoryAdaptiveWithholdingManifestStore();
        AdaptiveWithholdingManifest item = AdaptiveWithholdingManifests.newAdaptiveWithholdingManifest("code-800", "title-738");
        store.save(item);
        AdaptiveWithholdingManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
