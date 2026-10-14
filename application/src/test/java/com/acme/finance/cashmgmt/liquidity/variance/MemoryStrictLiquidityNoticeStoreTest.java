package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictLiquidityNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictLiquidityNoticeStore store = StrictLiquidityNoticeStores.newMemoryStrictLiquidityNoticeStore();
        StrictLiquidityNotice item = StrictLiquidityNotices.newStrictLiquidityNotice("code-950", "name-383");
        store.save(item);
        StrictLiquidityNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
