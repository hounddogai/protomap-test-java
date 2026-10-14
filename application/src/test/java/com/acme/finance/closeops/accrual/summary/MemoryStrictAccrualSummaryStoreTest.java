package com.acme.finance.closeops.accrual.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictAccrualSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictAccrualSummaryStore store = StrictAccrualSummaryStores.newMemoryStrictAccrualSummaryStore();
        StrictAccrualSummary item = StrictAccrualSummaries.newStrictAccrualSummary("code-319", "title-206");
        store.save(item);
        StrictAccrualSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
