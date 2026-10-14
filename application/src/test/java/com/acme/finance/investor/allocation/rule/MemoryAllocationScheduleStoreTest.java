package com.acme.finance.investor.allocation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationScheduleStore store = AllocationScheduleStores.newMemoryAllocationScheduleStore();
        AllocationSchedule item = AllocationSchedules.newAllocationSchedule("code-512", "label-974");
        store.save(item);
        AllocationSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
