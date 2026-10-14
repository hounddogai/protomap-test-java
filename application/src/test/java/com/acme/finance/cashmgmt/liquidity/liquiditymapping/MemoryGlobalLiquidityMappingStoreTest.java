package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalLiquidityMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalLiquidityMappingStore store = GlobalLiquidityMappingStores.newMemoryGlobalLiquidityMappingStore();
        GlobalLiquidityMapping item = GlobalLiquidityMappings.newGlobalLiquidityMapping("code-104", "label-250");
        store.save(item);
        GlobalLiquidityMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
