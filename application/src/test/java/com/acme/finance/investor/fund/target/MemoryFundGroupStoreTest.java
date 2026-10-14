package com.acme.finance.investor.fund.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        FundGroupStore store = FundGroupStores.newMemoryFundGroupStore();
        FundGroup item = FundGroups.newFundGroup("code-464", "title-49");
        store.save(item);
        FundGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
