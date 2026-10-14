package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalFundRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalFundRecordStore store = SeasonalFundRecordStores.newMemorySeasonalFundRecordStore();
        SeasonalFundRecord item = SeasonalFundRecords.newSeasonalFundRecord("code-229", "title-945");
        store.save(item);
        SeasonalFundRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
