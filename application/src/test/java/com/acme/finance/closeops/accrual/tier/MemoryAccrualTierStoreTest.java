package com.acme.finance.closeops.accrual.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualTierStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualTierStore store = AccrualTierStores.newMemoryAccrualTierStore();
        AccrualTier item = AccrualTiers.newAccrualTier("code-982", "name-993");
        store.save(item);
        AccrualTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
