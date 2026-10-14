package com.acme.finance.cashmgmt.liquidity.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLiquidityDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        LiquidityDigestStore store = LiquidityDigestStores.newMemoryLiquidityDigestStore();
        LiquidityDigest item = LiquidityDigests.newLiquidityDigest("code-838", "label-106");
        store.save(item);
        LiquidityDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
