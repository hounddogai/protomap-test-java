package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationEstimateStore store = AllocationEstimateStores.newMemoryAllocationEstimateStore();
        AllocationEstimate item = AllocationEstimates.newAllocationEstimate("code-849", "name-7");
        store.save(item);
        AllocationEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
