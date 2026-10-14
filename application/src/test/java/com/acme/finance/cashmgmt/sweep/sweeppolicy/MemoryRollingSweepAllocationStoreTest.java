package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingSweepAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingSweepAllocationStore store = RollingSweepAllocationStores.newMemoryRollingSweepAllocationStore();
        RollingSweepAllocation item = RollingSweepAllocations.newRollingSweepAllocation("code-186", "title-618");
        store.save(item);
        RollingSweepAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
