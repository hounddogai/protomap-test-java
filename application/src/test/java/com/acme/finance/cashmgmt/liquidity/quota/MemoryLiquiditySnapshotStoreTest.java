package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLiquiditySnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        LiquiditySnapshotStore store = LiquiditySnapshotStores.newMemoryLiquiditySnapshotStore();
        LiquiditySnapshot item = LiquiditySnapshots.newLiquiditySnapshot("code-936", "label-697");
        store.save(item);
        LiquiditySnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
