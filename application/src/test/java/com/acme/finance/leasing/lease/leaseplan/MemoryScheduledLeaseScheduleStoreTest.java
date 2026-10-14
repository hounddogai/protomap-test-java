package com.acme.finance.leasing.lease.leaseplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledLeaseScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledLeaseScheduleStore store = ScheduledLeaseScheduleStores.newMemoryScheduledLeaseScheduleStore();
        ScheduledLeaseSchedule item = ScheduledLeaseSchedules.newScheduledLeaseSchedule("code-2", "name-420");
        store.save(item);
        ScheduledLeaseSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
