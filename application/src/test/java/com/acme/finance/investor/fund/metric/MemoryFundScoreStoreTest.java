package com.acme.finance.investor.fund.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        FundScoreStore store = FundScoreStores.newMemoryFundScoreStore();
        FundScore item = FundScores.newFundScore("code-431", "title-988");
        store.save(item);
        FundScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
