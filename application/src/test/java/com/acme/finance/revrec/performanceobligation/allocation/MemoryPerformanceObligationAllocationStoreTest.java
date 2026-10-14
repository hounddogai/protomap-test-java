package com.acme.finance.revrec.performanceobligation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPerformanceObligationAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        PerformanceObligationAllocationStore store = PerformanceObligationAllocationStores.newMemoryPerformanceObligationAllocationStore();
        PerformanceObligationAllocation item = PerformanceObligationAllocations.newPerformanceObligationAllocation("code-230", "name-769");
        store.save(item);
        PerformanceObligationAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
