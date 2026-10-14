package com.acme.finance.cashmgmt.liquidity.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLiquidityCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        LiquidityCheckpointStore store = LiquidityCheckpointStores.newMemoryLiquidityCheckpointStore();
        LiquidityCheckpoint item = LiquidityCheckpoints.newLiquidityCheckpoint("code-757", "label-96");
        store.save(item);
        LiquidityCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
