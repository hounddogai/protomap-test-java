package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundTierStoreTest {
    @Test
    void findsWhatItSaved() {
        FundTierStore store = FundTierStores.newMemoryFundTierStore();
        FundTier item = FundTiers.newFundTier("code-539", "title-919");
        store.save(item);
        FundTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
