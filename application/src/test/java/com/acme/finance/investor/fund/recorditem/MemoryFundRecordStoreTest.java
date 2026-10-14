package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        FundRecordStore store = FundRecordStores.newMemoryFundRecordStore();
        FundRecord item = FundRecords.newFundRecord("code-675", "title-731");
        store.save(item);
        FundRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
