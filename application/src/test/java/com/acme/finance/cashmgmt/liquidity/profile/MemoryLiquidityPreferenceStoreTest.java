package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLiquidityPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        LiquidityPreferenceStore store = LiquidityPreferenceStores.newMemoryLiquidityPreferenceStore();
        LiquidityPreference item = LiquidityPreferences.newLiquidityPreference("code-499", "name-23");
        store.save(item);
        LiquidityPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
