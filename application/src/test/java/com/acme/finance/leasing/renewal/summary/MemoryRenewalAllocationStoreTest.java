package com.acme.finance.leasing.renewal.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRenewalAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        RenewalAllocationStore store = RenewalAllocationStores.newMemoryRenewalAllocationStore();
        RenewalAllocation item = RenewalAllocations.newRenewalAllocation("code-601", "title-961");
        store.save(item);
        RenewalAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
