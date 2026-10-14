package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledPeriodCloseAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledPeriodCloseAllocationStore store = ScheduledPeriodCloseAllocationStores.newMemoryScheduledPeriodCloseAllocationStore();
        ScheduledPeriodCloseAllocation item = ScheduledPeriodCloseAllocations.newScheduledPeriodCloseAllocation("code-199", "label-719");
        store.save(item);
        ScheduledPeriodCloseAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
