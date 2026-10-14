package com.acme.finance.leasing.rightofuse.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingRightOfUseAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingRightOfUseAllocationStore store = PendingRightOfUseAllocationStores.newMemoryPendingRightOfUseAllocationStore();
        PendingRightOfUseAllocation item = PendingRightOfUseAllocations.newPendingRightOfUseAllocation("code-549", "title-35");
        store.save(item);
        PendingRightOfUseAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
