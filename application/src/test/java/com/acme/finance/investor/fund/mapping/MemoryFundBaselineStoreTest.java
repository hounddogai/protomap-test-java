package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        FundBaselineStore store = FundBaselineStores.newMemoryFundBaselineStore();
        FundBaseline item = FundBaselines.newFundBaseline("code-542", "name-648");
        store.save(item);
        FundBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
