package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDriverAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        DriverAllocationStore store = DriverAllocationStores.newMemoryDriverAllocationStore();
        DriverAllocation item = DriverAllocations.newDriverAllocation("code-356", "name-213");
        store.save(item);
        DriverAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
