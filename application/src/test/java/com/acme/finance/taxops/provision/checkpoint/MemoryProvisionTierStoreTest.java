package com.acme.finance.taxops.provision.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryProvisionTierStoreTest {
    @Test
    void findsWhatItSaved() {
        ProvisionTierStore store = ProvisionTierStores.newMemoryProvisionTierStore();
        ProvisionTier item = ProvisionTiers.newProvisionTier("code-755", "title-976");
        store.save(item);
        ProvisionTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
