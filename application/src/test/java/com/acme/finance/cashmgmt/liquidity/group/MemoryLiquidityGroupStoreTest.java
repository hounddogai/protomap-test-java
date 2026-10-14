package com.acme.finance.cashmgmt.liquidity.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLiquidityGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        LiquidityGroupStore store = LiquidityGroupStores.newMemoryLiquidityGroupStore();
        LiquidityGroup item = LiquidityGroups.newLiquidityGroup("code-517", "title-792");
        store.save(item);
        LiquidityGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
