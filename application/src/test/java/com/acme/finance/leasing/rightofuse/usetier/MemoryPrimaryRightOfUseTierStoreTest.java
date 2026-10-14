package com.acme.finance.leasing.rightofuse.usetier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryRightOfUseTierStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryRightOfUseTierStore store = PrimaryRightOfUseTierStores.newMemoryPrimaryRightOfUseTierStore();
        PrimaryRightOfUseTier item = PrimaryRightOfUseTiers.newPrimaryRightOfUseTier("code-607", "title-164");
        store.save(item);
        PrimaryRightOfUseTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
