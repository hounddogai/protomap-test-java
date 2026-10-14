package com.acme.finance.taxops.provision.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryProvisionRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        ProvisionRequestStore store = ProvisionRequestStores.newMemoryProvisionRequestStore();
        ProvisionRequest item = ProvisionRequests.newProvisionRequest("code-279", "label-808");
        store.save(item);
        ProvisionRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
