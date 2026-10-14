package com.acme.finance.closeops.periodclose.closeallocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledPeriodCloseRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledPeriodCloseRecordStore store = ScheduledPeriodCloseRecordStores.newMemoryScheduledPeriodCloseRecordStore();
        ScheduledPeriodCloseRecord item = ScheduledPeriodCloseRecords.newScheduledPeriodCloseRecord("code-628", "label-44");
        store.save(item);
        ScheduledPeriodCloseRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
