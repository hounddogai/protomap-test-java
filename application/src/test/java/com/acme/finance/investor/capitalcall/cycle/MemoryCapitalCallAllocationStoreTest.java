package com.acme.finance.investor.capitalcall.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCapitalCallAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        CapitalCallAllocationStore store = CapitalCallAllocationStores.newMemoryCapitalCallAllocationStore();
        CapitalCallAllocation item = CapitalCallAllocations.newCapitalCallAllocation("code-978", "label-33");
        store.save(item);
        CapitalCallAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
