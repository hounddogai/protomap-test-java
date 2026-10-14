package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUseManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUseManifestStore store = RightOfUseManifestStores.newMemoryRightOfUseManifestStore();
        RightOfUseManifest item = RightOfUseManifests.newRightOfUseManifest("code-361", "title-510");
        store.save(item);
        RightOfUseManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
