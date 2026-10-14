package com.acme.finance.regreport.validation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryValidationManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        ValidationManifestStore store = ValidationManifestStores.newMemoryValidationManifestStore();
        ValidationManifest item = ValidationManifests.newValidationManifest("code-126", "name-43");
        store.save(item);
        ValidationManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
