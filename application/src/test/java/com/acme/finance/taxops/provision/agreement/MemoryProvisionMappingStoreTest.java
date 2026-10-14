package com.acme.finance.taxops.provision.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryProvisionMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        ProvisionMappingStore store = ProvisionMappingStores.newMemoryProvisionMappingStore();
        ProvisionMapping item = ProvisionMappings.newProvisionMapping("code-591", "name-247");
        store.save(item);
        ProvisionMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
