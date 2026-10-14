package com.acme.finance.investor.allocation.allocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryAllocationAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryAllocationAdjustmentStore store = PrimaryAllocationAdjustmentStores.newMemoryPrimaryAllocationAdjustmentStore();
        PrimaryAllocationAdjustment item = PrimaryAllocationAdjustments.newPrimaryAllocationAdjustment("code-231", "name-310");
        store.save(item);
        PrimaryAllocationAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
