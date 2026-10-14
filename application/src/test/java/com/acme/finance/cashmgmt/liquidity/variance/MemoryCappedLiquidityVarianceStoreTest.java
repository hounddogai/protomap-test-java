package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedLiquidityVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedLiquidityVarianceStore store = CappedLiquidityVarianceStores.newMemoryCappedLiquidityVarianceStore();
        CappedLiquidityVariance item = CappedLiquidityVariances.newCappedLiquidityVariance("code-595", "label-207");
        store.save(item);
        CappedLiquidityVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
