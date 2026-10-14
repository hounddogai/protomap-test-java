package com.acme.finance.cashmgmt.liquidity.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLiquidityThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        LiquidityThresholdStore store = LiquidityThresholdStores.newMemoryLiquidityThresholdStore();
        LiquidityThreshold item = LiquidityThresholds.newLiquidityThreshold("code-754", "name-309");
        store.save(item);
        LiquidityThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
