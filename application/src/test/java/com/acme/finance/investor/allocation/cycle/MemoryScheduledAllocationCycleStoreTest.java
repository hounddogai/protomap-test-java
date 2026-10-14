package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledAllocationCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledAllocationCycleStore store = ScheduledAllocationCycleStores.newMemoryScheduledAllocationCycleStore();
        ScheduledAllocationCycle item = ScheduledAllocationCycles.newScheduledAllocationCycle("code-703", "name-540");
        store.save(item);
        ScheduledAllocationCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
