package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLiquidityNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        LiquidityNoticeStore store = LiquidityNoticeStores.newMemoryLiquidityNoticeStore();
        LiquidityNotice item = LiquidityNotices.newLiquidityNotice("code-228", "label-153");
        store.save(item);
        LiquidityNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
