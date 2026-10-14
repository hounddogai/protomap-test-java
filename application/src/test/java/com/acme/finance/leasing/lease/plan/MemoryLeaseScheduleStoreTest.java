package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseScheduleStore store = LeaseScheduleStores.newMemoryLeaseScheduleStore();
        LeaseSchedule item = LeaseSchedules.newLeaseSchedule("code-610", "label-847");
        store.save(item);
        LeaseSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
