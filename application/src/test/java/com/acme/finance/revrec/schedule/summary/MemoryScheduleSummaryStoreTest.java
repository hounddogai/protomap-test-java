package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduleSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduleSummaryStore store = ScheduleSummaryStores.newMemoryScheduleSummaryStore();
        ScheduleSummary item = ScheduleSummaries.newScheduleSummary("code-428", "name-262");
        store.save(item);
        ScheduleSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
