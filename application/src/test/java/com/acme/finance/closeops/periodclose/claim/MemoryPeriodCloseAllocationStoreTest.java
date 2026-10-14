package com.acme.finance.closeops.periodclose.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodCloseAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodCloseAllocationStore store = PeriodCloseAllocationStores.newMemoryPeriodCloseAllocationStore();
        PeriodCloseAllocation item = PeriodCloseAllocations.newPeriodCloseAllocation("code-887", "label-382");
        store.save(item);
        PeriodCloseAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
