package com.acme.finance.leasing.lease.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseAllocationStore store = LeaseAllocationStores.newMemoryLeaseAllocationStore();
        LeaseAllocation item = LeaseAllocations.newLeaseAllocation("code-742", "label-571");
        store.save(item);
        LeaseAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
