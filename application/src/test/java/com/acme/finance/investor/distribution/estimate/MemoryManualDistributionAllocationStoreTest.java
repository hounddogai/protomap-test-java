package com.acme.finance.investor.distribution.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualDistributionAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualDistributionAllocationStore store = ManualDistributionAllocationStores.newMemoryManualDistributionAllocationStore();
        ManualDistributionAllocation item = ManualDistributionAllocations.newManualDistributionAllocation("code-292", "name-75");
        store.save(item);
        ManualDistributionAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
