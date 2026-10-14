package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLiquiditySummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        LiquiditySummaryStore store = LiquiditySummaryStores.newMemoryLiquiditySummaryStore();
        LiquiditySummary item = LiquiditySummaries.newLiquiditySummary("code-721", "title-370");
        store.save(item);
        LiquiditySummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
