package com.acme.finance.spendctl.spendlimit.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySpendLimitBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        SpendLimitBundleStore store = SpendLimitBundleStores.newMemorySpendLimitBundleStore();
        SpendLimitBundle item = SpendLimitBundles.newSpendLimitBundle("code-144", "title-590");
        store.save(item);
        SpendLimitBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
