package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryProvisionAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        ProvisionAllocationStore store = ProvisionAllocationStores.newMemoryProvisionAllocationStore();
        ProvisionAllocation item = ProvisionAllocations.newProvisionAllocation("code-722", "title-953");
        store.save(item);
        ProvisionAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
