package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyFundBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyFundBaselineStore store = LegacyFundBaselineStores.newMemoryLegacyFundBaselineStore();
        LegacyFundBaseline item = LegacyFundBaselines.newLegacyFundBaseline("code-267", "title-227");
        store.save(item);
        LegacyFundBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
