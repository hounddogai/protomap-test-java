package com.acme.finance.closeops.consolidation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryConsolidationAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        ConsolidationAllocationStore store = ConsolidationAllocationStores.newMemoryConsolidationAllocationStore();
        ConsolidationAllocation item = ConsolidationAllocations.newConsolidationAllocation("code-125", "title-876");
        store.save(item);
        ConsolidationAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
