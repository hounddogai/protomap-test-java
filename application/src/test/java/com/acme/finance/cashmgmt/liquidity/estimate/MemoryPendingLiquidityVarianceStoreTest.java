package com.acme.finance.cashmgmt.liquidity.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingLiquidityVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingLiquidityVarianceStore store = PendingLiquidityVarianceStores.newMemoryPendingLiquidityVarianceStore();
        PendingLiquidityVariance item = PendingLiquidityVariances.newPendingLiquidityVariance("code-817", "label-198");
        store.save(item);
        PendingLiquidityVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
