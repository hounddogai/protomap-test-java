package com.acme.finance.cashmgmt.liquidity.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLiquidityScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        LiquidityScoreStore store = LiquidityScoreStores.newMemoryLiquidityScoreStore();
        LiquidityScore item = LiquidityScores.newLiquidityScore("code-622", "name-356");
        store.save(item);
        LiquidityScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
