package com.acme.finance.fpna.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationVarianceStore store = AllocationVarianceStores.newMemoryAllocationVarianceStore();
        AllocationVariance item = AllocationVariances.newAllocationVariance("code-454", "name-307");
        store.save(item);
        AllocationVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
