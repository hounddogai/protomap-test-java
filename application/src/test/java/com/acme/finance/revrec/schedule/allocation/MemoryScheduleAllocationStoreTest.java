package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduleAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduleAllocationStore store = ScheduleAllocationStores.newMemoryScheduleAllocationStore();
        ScheduleAllocation item = ScheduleAllocations.newScheduleAllocation("code-725", "label-736");
        store.save(item);
        ScheduleAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
