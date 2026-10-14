package com.acme.finance.investor.fund.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        FundSummaryStore store = FundSummaryStores.newMemoryFundSummaryStore();
        FundSummary item = FundSummaries.newFundSummary("code-332", "name-84");
        store.save(item);
        FundSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
