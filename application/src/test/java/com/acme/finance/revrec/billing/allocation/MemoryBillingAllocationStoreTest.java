package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBillingAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        BillingAllocationStore store = BillingAllocationStores.newMemoryBillingAllocationStore();
        BillingAllocation item = BillingAllocations.newBillingAllocation("code-890", "title-203");
        store.save(item);
        BillingAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
