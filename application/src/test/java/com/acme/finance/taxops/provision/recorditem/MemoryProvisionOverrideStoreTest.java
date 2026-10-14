package com.acme.finance.taxops.provision.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryProvisionOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        ProvisionOverrideStore store = ProvisionOverrideStores.newMemoryProvisionOverrideStore();
        ProvisionOverride item = ProvisionOverrides.newProvisionOverride("code-584", "name-111");
        store.save(item);
        ProvisionOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
