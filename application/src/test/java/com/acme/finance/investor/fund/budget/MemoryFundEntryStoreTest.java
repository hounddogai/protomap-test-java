package com.acme.finance.investor.fund.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        FundEntryStore store = FundEntryStores.newMemoryFundEntryStore();
        FundEntry item = FundEntries.newFundEntry("code-965", "name-795");
        store.save(item);
        FundEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
