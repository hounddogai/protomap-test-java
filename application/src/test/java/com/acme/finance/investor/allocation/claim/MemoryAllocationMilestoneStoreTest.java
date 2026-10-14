package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationMilestoneStore store = AllocationMilestoneStores.newMemoryAllocationMilestoneStore();
        AllocationMilestone item = AllocationMilestones.newAllocationMilestone("code-128", "title-758");
        store.save(item);
        AllocationMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
