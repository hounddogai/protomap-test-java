package com.acme.finance.cashmgmt.pool.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalPoolTierStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalPoolTierStore store = GlobalPoolTierStores.newMemoryGlobalPoolTierStore();
        GlobalPoolTier item = GlobalPoolTiers.newGlobalPoolTier("code-337", "label-418");
        store.save(item);
        GlobalPoolTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
