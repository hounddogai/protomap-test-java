package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalLiquidityCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalLiquidityCheckpointStore store = SeasonalLiquidityCheckpointStores.newMemorySeasonalLiquidityCheckpointStore();
        SeasonalLiquidityCheckpoint item = SeasonalLiquidityCheckpoints.newSeasonalLiquidityCheckpoint("code-629", "label-478");
        store.save(item);
        SeasonalLiquidityCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
