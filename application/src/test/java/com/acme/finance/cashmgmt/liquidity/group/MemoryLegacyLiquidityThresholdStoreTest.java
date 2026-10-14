package com.acme.finance.cashmgmt.liquidity.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyLiquidityThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyLiquidityThresholdStore store = LegacyLiquidityThresholdStores.newMemoryLegacyLiquidityThresholdStore();
        LegacyLiquidityThreshold item = LegacyLiquidityThresholds.newLegacyLiquidityThreshold("code-192", "label-616");
        store.save(item);
        LegacyLiquidityThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
