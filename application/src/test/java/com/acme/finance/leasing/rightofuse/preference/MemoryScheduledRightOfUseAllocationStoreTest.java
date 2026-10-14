package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledRightOfUseAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledRightOfUseAllocationStore store = ScheduledRightOfUseAllocationStores.newMemoryScheduledRightOfUseAllocationStore();
        ScheduledRightOfUseAllocation item = ScheduledRightOfUseAllocations.newScheduledRightOfUseAllocation("code-870", "title-105");
        store.save(item);
        ScheduledRightOfUseAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
