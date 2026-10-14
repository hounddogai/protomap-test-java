package com.acme.finance.investor.fund.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        FundWindowStore store = FundWindowStores.newMemoryFundWindowStore();
        FundWindow item = FundWindows.newFundWindow("code-485", "label-666");
        store.save(item);
        FundWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
