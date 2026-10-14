package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingFundWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingFundWindowStore store = RollingFundWindowStores.newMemoryRollingFundWindowStore();
        RollingFundWindow item = RollingFundWindows.newRollingFundWindow("code-92", "name-608");
        store.save(item);
        RollingFundWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
