package com.acme.finance.revrec.deferral.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralAllocationStore store = DeferralAllocationStores.newMemoryDeferralAllocationStore();
        DeferralAllocation item = DeferralAllocations.newDeferralAllocation("code-205", "title-540");
        store.save(item);
        DeferralAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
