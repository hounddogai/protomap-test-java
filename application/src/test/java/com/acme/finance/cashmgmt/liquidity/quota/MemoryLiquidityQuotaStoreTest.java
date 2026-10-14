package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLiquidityQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        LiquidityQuotaStore store = LiquidityQuotaStores.newMemoryLiquidityQuotaStore();
        LiquidityQuota item = LiquidityQuotas.newLiquidityQuota("code-99", "label-701");
        store.save(item);
        LiquidityQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
