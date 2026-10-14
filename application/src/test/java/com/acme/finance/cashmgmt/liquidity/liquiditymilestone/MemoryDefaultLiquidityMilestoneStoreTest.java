package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultLiquidityMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultLiquidityMilestoneStore store = DefaultLiquidityMilestoneStores.newMemoryDefaultLiquidityMilestoneStore();
        DefaultLiquidityMilestone item = DefaultLiquidityMilestones.newDefaultLiquidityMilestone("code-988", "name-415");
        store.save(item);
        DefaultLiquidityMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
