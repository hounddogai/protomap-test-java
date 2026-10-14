package com.acme.finance.taxops.provision.provisionprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientProvisionBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientProvisionBundleStore store = LenientProvisionBundleStores.newMemoryLenientProvisionBundleStore();
        LenientProvisionBundle item = LenientProvisionBundles.newLenientProvisionBundle("code-136", "name-245");
        store.save(item);
        LenientProvisionBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
