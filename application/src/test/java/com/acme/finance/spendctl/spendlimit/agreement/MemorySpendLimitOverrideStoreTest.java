package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySpendLimitOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        SpendLimitOverrideStore store = SpendLimitOverrideStores.newMemorySpendLimitOverrideStore();
        SpendLimitOverride item = SpendLimitOverrides.newSpendLimitOverride("code-480", "title-814");
        store.save(item);
        SpendLimitOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
