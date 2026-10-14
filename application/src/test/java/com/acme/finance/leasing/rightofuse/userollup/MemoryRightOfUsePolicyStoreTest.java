package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUsePolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUsePolicyStore store = RightOfUsePolicyStores.newMemoryRightOfUsePolicyStore();
        RightOfUsePolicy item = RightOfUsePolicies.newRightOfUsePolicy("code-373", "title-650");
        store.save(item);
        RightOfUsePolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
