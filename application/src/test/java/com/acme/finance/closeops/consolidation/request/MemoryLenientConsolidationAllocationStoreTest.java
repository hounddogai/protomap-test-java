package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientConsolidationAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientConsolidationAllocationStore store = LenientConsolidationAllocationStores.newMemoryLenientConsolidationAllocationStore();
        LenientConsolidationAllocation item = LenientConsolidationAllocations.newLenientConsolidationAllocation("code-822", "name-99");
        store.save(item);
        LenientConsolidationAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
