package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUseTierStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUseTierStore store = RightOfUseTierStores.newMemoryRightOfUseTierStore();
        RightOfUseTier item = RightOfUseTiers.newRightOfUseTier("code-493", "name-747");
        store.save(item);
        RightOfUseTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
