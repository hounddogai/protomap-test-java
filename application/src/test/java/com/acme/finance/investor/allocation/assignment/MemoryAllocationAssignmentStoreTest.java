package com.acme.finance.investor.allocation.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationAssignmentStore store = AllocationAssignmentStores.newMemoryAllocationAssignmentStore();
        AllocationAssignment item = AllocationAssignments.newAllocationAssignment("code-990", "title-864");
        store.save(item);
        AllocationAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
