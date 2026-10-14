package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLiquidityTierStoreTest {
    @Test
    void findsWhatItSaved() {
        LiquidityTierStore store = LiquidityTierStores.newMemoryLiquidityTierStore();
        LiquidityTier item = LiquidityTiers.newLiquidityTier("code-661", "label-717");
        store.save(item);
        LiquidityTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
