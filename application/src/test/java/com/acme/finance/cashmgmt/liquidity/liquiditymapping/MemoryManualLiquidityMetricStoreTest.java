package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualLiquidityMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualLiquidityMetricStore store = ManualLiquidityMetricStores.newMemoryManualLiquidityMetricStore();
        ManualLiquidityMetric item = ManualLiquidityMetrics.newManualLiquidityMetric("code-105", "name-1");
        store.save(item);
        ManualLiquidityMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
