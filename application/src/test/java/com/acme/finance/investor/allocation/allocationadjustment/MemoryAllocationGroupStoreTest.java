package com.acme.finance.investor.allocation.allocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationGroupStore store = AllocationGroupStores.newMemoryAllocationGroupStore();
        AllocationGroup item = AllocationGroups.newAllocationGroup("code-455", "label-550");
        store.save(item);
        AllocationGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
