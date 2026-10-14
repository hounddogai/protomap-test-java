package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUseBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUseBundleStore store = RightOfUseBundleStores.newMemoryRightOfUseBundleStore();
        RightOfUseBundle item = RightOfUseBundles.newRightOfUseBundle("code-781", "name-305");
        store.save(item);
        RightOfUseBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
