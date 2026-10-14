package com.acme.finance.cashmgmt.liquidity.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLiquidityDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        LiquidityDraftStore store = LiquidityDraftStores.newMemoryLiquidityDraftStore();
        LiquidityDraft item = LiquidityDrafts.newLiquidityDraft("code-249", "name-335");
        store.save(item);
        LiquidityDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
