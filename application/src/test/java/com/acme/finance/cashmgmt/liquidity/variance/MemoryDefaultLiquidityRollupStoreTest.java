package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultLiquidityRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultLiquidityRollupStore store = DefaultLiquidityRollupStores.newMemoryDefaultLiquidityRollupStore();
        DefaultLiquidityRollup item = DefaultLiquidityRollups.newDefaultLiquidityRollup("code-971", "title-998");
        store.save(item);
        DefaultLiquidityRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
