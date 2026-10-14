package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        FundScheduleStore store = FundScheduleStores.newMemoryFundScheduleStore();
        FundSchedule item = FundSchedules.newFundSchedule("code-975", "label-388");
        store.save(item);
        FundSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
