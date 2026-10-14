package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalLeaseScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalLeaseScheduleStore store = GlobalLeaseScheduleStores.newMemoryGlobalLeaseScheduleStore();
        GlobalLeaseSchedule item = GlobalLeaseSchedules.newGlobalLeaseSchedule("code-250", "label-611");
        store.save(item);
        GlobalLeaseSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
