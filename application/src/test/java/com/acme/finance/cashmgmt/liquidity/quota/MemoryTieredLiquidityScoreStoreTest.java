package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredLiquidityScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredLiquidityScoreStore store = TieredLiquidityScoreStores.newMemoryTieredLiquidityScoreStore();
        TieredLiquidityScore item = TieredLiquidityScores.newTieredLiquidityScore("code-231", "title-516");
        store.save(item);
        TieredLiquidityScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
