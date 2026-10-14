package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveCreditLineManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveCreditLineManifestStore store = AdaptiveCreditLineManifestStores.newMemoryAdaptiveCreditLineManifestStore();
        AdaptiveCreditLineManifest item = AdaptiveCreditLineManifests.newAdaptiveCreditLineManifest("code-744", "label-562");
        store.save(item);
        AdaptiveCreditLineManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
