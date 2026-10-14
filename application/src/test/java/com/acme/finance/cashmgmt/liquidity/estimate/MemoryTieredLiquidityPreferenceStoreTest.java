package com.acme.finance.cashmgmt.liquidity.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredLiquidityPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredLiquidityPreferenceStore store = TieredLiquidityPreferenceStores.newMemoryTieredLiquidityPreferenceStore();
        TieredLiquidityPreference item = TieredLiquidityPreferences.newTieredLiquidityPreference("code-685", "label-170");
        store.save(item);
        TieredLiquidityPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
