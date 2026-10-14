package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        FundThresholdStore store = FundThresholdStores.newMemoryFundThresholdStore();
        FundThreshold item = FundThresholds.newFundThreshold("code-456", "title-638");
        store.save(item);
        FundThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
