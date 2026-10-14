package com.acme.finance.leasing.rightofuse.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryRightOfUseOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryRightOfUseOverrideStore store = PrimaryRightOfUseOverrideStores.newMemoryPrimaryRightOfUseOverrideStore();
        PrimaryRightOfUseOverride item = PrimaryRightOfUseOverrides.newPrimaryRightOfUseOverride("code-144", "title-872");
        store.save(item);
        PrimaryRightOfUseOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
