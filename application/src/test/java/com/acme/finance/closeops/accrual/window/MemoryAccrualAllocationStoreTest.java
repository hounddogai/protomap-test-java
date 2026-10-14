package com.acme.finance.closeops.accrual.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualAllocationStore store = AccrualAllocationStores.newMemoryAccrualAllocationStore();
        AccrualAllocation item = AccrualAllocations.newAccrualAllocation("code-64", "label-376");
        store.save(item);
        AccrualAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
