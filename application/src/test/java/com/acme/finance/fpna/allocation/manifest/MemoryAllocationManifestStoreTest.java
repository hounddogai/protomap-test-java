package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationManifestStore store = AllocationManifestStores.newMemoryAllocationManifestStore();
        AllocationManifest item = AllocationManifests.newAllocationManifest("code-538", "name-983");
        store.save(item);
        AllocationManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
