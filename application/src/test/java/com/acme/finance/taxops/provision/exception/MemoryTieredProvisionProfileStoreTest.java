package com.acme.finance.taxops.provision.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredProvisionProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredProvisionProfileStore store = TieredProvisionProfileStores.newMemoryTieredProvisionProfileStore();
        TieredProvisionProfile item = TieredProvisionProfiles.newTieredProvisionProfile("code-160", "label-871");
        store.save(item);
        TieredProvisionProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
