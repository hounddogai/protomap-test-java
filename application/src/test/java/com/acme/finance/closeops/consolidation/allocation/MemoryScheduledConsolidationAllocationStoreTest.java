package com.acme.finance.closeops.consolidation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledConsolidationAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledConsolidationAllocationStore store = ScheduledConsolidationAllocationStores.newMemoryScheduledConsolidationAllocationStore();
        ScheduledConsolidationAllocation item = ScheduledConsolidationAllocations.newScheduledConsolidationAllocation("code-673", "name-528");
        store.save(item);
        ScheduledConsolidationAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
