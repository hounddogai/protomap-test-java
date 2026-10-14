package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryProvisionBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        ProvisionBundleStore store = ProvisionBundleStores.newMemoryProvisionBundleStore();
        ProvisionBundle item = ProvisionBundles.newProvisionBundle("code-455", "label-998");
        store.save(item);
        ProvisionBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
