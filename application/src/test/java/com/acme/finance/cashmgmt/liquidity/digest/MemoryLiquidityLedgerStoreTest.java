package com.acme.finance.cashmgmt.liquidity.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLiquidityLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        LiquidityLedgerStore store = LiquidityLedgerStores.newMemoryLiquidityLedgerStore();
        LiquidityLedger item = LiquidityLedgers.newLiquidityLedger("code-561", "title-324");
        store.save(item);
        LiquidityLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
