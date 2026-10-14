package com.acme.finance.credit.rating.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledRatingSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledRatingSummaryStore store = ScheduledRatingSummaryStores.newMemoryScheduledRatingSummaryStore();
        ScheduledRatingSummary item = ScheduledRatingSummaries.newScheduledRatingSummary("code-87", "name-846");
        store.save(item);
        ScheduledRatingSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
