package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLiquidityTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        LiquidityTemplateStore store = LiquidityTemplateStores.newMemoryLiquidityTemplateStore();
        LiquidityTemplate item = LiquidityTemplates.newLiquidityTemplate("code-231", "title-879");
        store.save(item);
        LiquidityTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
