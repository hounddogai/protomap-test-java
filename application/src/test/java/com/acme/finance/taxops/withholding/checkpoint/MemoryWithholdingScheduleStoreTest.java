package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingScheduleStore store = WithholdingScheduleStores.newMemoryWithholdingScheduleStore();
        WithholdingSchedule item = WithholdingSchedules.newWithholdingSchedule("code-391", "label-804");
        store.save(item);
        WithholdingSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
