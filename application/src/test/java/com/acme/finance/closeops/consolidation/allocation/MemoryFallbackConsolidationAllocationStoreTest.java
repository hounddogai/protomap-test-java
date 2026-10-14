package com.acme.finance.closeops.consolidation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackConsolidationAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackConsolidationAllocationStore store = FallbackConsolidationAllocationStores.newMemoryFallbackConsolidationAllocationStore();
        FallbackConsolidationAllocation item = FallbackConsolidationAllocations.newFallbackConsolidationAllocation("code-441", "title-788");
        store.save(item);
        FallbackConsolidationAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
