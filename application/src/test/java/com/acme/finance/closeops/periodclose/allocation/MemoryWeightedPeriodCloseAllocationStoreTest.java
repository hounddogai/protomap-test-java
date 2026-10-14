package com.acme.finance.closeops.periodclose.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedPeriodCloseAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedPeriodCloseAllocationStore store = WeightedPeriodCloseAllocationStores.newMemoryWeightedPeriodCloseAllocationStore();
        WeightedPeriodCloseAllocation item = WeightedPeriodCloseAllocations.newWeightedPeriodCloseAllocation("code-224", "label-424");
        store.save(item);
        WeightedPeriodCloseAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
