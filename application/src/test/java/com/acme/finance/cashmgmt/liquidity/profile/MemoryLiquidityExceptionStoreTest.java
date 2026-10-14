package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLiquidityExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        LiquidityExceptionStore store = LiquidityExceptionStores.newMemoryLiquidityExceptionStore();
        LiquidityException item = LiquidityExceptions.newLiquidityException("code-60", "name-873");
        store.save(item);
        LiquidityException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
