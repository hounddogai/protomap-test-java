package com.acme.finance.investor.allocation.allocationvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictAllocationCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictAllocationCycleStore store = StrictAllocationCycleStores.newMemoryStrictAllocationCycleStore();
        StrictAllocationCycle item = StrictAllocationCycles.newStrictAllocationCycle("code-401", "label-613");
        store.save(item);
        StrictAllocationCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
