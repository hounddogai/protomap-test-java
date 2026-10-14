package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalFundVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalFundVarianceStore store = GlobalFundVarianceStores.newMemoryGlobalFundVarianceStore();
        GlobalFundVariance item = GlobalFundVariances.newGlobalFundVariance("code-341", "name-560");
        store.save(item);
        GlobalFundVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
