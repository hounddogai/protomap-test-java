package com.acme.finance.leasing.rightofuse.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedRightOfUseAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedRightOfUseAllocationStore store = WeightedRightOfUseAllocationStores.newMemoryWeightedRightOfUseAllocationStore();
        WeightedRightOfUseAllocation item = WeightedRightOfUseAllocations.newWeightedRightOfUseAllocation("code-665", "label-484");
        store.save(item);
        WeightedRightOfUseAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
