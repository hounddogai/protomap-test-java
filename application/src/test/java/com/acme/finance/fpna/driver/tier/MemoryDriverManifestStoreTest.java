package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDriverManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        DriverManifestStore store = DriverManifestStores.newMemoryDriverManifestStore();
        DriverManifest item = DriverManifests.newDriverManifest("code-678", "name-334");
        store.save(item);
        DriverManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
