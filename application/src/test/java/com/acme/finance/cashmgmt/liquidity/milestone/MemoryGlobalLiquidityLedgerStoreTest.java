package com.acme.finance.cashmgmt.liquidity.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalLiquidityLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalLiquidityLedgerStore store = GlobalLiquidityLedgerStores.newMemoryGlobalLiquidityLedgerStore();
        GlobalLiquidityLedger item = GlobalLiquidityLedgers.newGlobalLiquidityLedger("code-629", "label-461");
        store.save(item);
        GlobalLiquidityLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
