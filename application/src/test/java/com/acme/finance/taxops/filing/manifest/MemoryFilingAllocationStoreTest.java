package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingAllocationStore store = FilingAllocationStores.newMemoryFilingAllocationStore();
        FilingAllocation item = FilingAllocations.newFilingAllocation("code-42", "title-159");
        store.save(item);
        FilingAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
