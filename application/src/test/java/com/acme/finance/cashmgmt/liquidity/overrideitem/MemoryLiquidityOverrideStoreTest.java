package com.acme.finance.cashmgmt.liquidity.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLiquidityOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        LiquidityOverrideStore store = LiquidityOverrideStores.newMemoryLiquidityOverrideStore();
        LiquidityOverride item = LiquidityOverrides.newLiquidityOverride("code-795", "title-979");
        store.save(item);
        LiquidityOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
