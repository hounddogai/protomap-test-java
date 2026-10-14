package com.acme.finance.leasing.lease.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseManifestStore store = LeaseManifestStores.newMemoryLeaseManifestStore();
        LeaseManifest item = LeaseManifests.newLeaseManifest("code-262", "name-92");
        store.save(item);
        LeaseManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
