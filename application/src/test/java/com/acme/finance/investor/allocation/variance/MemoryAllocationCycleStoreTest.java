package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationCycleStore store = AllocationCycleStores.newMemoryAllocationCycleStore();
        AllocationCycle item = AllocationCycles.newAllocationCycle("code-937", "title-156");
        store.save(item);
        AllocationCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
