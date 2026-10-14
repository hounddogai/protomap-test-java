package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingDriverSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingDriverSummaryStore store = PendingDriverSummaryStores.newMemoryPendingDriverSummaryStore();
        PendingDriverSummary item = PendingDriverSummaries.newPendingDriverSummary("code-530", "name-693");
        store.save(item);
        PendingDriverSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
