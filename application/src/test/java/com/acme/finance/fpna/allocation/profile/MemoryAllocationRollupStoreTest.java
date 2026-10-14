package com.acme.finance.fpna.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationRollupStore store = AllocationRollupStores.newMemoryAllocationRollupStore();
        AllocationRollup item = AllocationRollups.newAllocationRollup("code-851", "name-769");
        store.save(item);
        AllocationRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
