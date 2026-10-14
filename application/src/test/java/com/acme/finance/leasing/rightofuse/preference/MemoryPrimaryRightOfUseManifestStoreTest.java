package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryRightOfUseManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryRightOfUseManifestStore store = PrimaryRightOfUseManifestStores.newMemoryPrimaryRightOfUseManifestStore();
        PrimaryRightOfUseManifest item = PrimaryRightOfUseManifests.newPrimaryRightOfUseManifest("code-617", "title-15");
        store.save(item);
        PrimaryRightOfUseManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
