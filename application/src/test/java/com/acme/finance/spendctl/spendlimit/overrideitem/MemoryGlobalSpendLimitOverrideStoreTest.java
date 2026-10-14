package com.acme.finance.spendctl.spendlimit.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalSpendLimitOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalSpendLimitOverrideStore store = GlobalSpendLimitOverrideStores.newMemoryGlobalSpendLimitOverrideStore();
        GlobalSpendLimitOverride item = GlobalSpendLimitOverrides.newGlobalSpendLimitOverride("code-482", "label-841");
        store.save(item);
        GlobalSpendLimitOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
