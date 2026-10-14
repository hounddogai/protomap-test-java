package com.acme.finance.closeops.periodclose.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodCloseSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodCloseSummaryStore store = PeriodCloseSummaryStores.newMemoryPeriodCloseSummaryStore();
        PeriodCloseSummary item = PeriodCloseSummaries.newPeriodCloseSummary("code-399", "title-819");
        store.save(item);
        PeriodCloseSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
