package com.acme.finance.cashmgmt.sweep.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySweepAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        SweepAllocationStore store = SweepAllocationStores.newMemorySweepAllocationStore();
        SweepAllocation item = SweepAllocations.newSweepAllocation("code-903", "title-890");
        store.save(item);
        SweepAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
