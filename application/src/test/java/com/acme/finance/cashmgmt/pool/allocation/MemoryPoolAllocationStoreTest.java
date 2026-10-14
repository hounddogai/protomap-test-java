package com.acme.finance.cashmgmt.pool.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPoolAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        PoolAllocationStore store = PoolAllocationStores.newMemoryPoolAllocationStore();
        PoolAllocation item = PoolAllocations.newPoolAllocation("code-676", "title-312");
        store.save(item);
        PoolAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
