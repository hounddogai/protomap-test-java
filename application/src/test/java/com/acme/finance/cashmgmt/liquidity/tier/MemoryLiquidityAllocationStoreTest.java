package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLiquidityAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        LiquidityAllocationStore store = LiquidityAllocationStores.newMemoryLiquidityAllocationStore();
        LiquidityAllocation item = LiquidityAllocations.newLiquidityAllocation("code-955", "name-822");
        store.save(item);
        LiquidityAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
