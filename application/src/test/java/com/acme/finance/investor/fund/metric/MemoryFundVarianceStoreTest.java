package com.acme.finance.investor.fund.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        FundVarianceStore store = FundVarianceStores.newMemoryFundVarianceStore();
        FundVariance item = FundVariances.newFundVariance("code-312", "name-964");
        store.save(item);
        FundVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
