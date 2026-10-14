package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationOverrideStore store = AllocationOverrideStores.newMemoryAllocationOverrideStore();
        AllocationOverride item = AllocationOverrides.newAllocationOverride("code-787", "name-905");
        store.save(item);
        AllocationOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
