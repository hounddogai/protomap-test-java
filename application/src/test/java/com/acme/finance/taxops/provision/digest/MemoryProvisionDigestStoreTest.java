package com.acme.finance.taxops.provision.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryProvisionDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        ProvisionDigestStore store = ProvisionDigestStores.newMemoryProvisionDigestStore();
        ProvisionDigest item = ProvisionDigests.newProvisionDigest("code-459", "name-682");
        store.save(item);
        ProvisionDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
