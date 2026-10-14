package com.acme.finance.cashmgmt.liquidity.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLiquiditySegmentStoreTest {
    @Test
    void findsWhatItSaved() {
        LiquiditySegmentStore store = LiquiditySegmentStores.newMemoryLiquiditySegmentStore();
        LiquiditySegment item = LiquiditySegments.newLiquiditySegment("code-582", "name-38");
        store.save(item);
        LiquiditySegment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
