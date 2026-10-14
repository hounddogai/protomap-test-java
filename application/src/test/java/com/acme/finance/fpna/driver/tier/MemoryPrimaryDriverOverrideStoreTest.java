package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryDriverOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryDriverOverrideStore store = PrimaryDriverOverrideStores.newMemoryPrimaryDriverOverrideStore();
        PrimaryDriverOverride item = PrimaryDriverOverrides.newPrimaryDriverOverride("code-961", "label-102");
        store.save(item);
        PrimaryDriverOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
