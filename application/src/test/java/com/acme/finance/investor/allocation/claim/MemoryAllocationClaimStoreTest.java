package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationClaimStore store = AllocationClaimStores.newMemoryAllocationClaimStore();
        AllocationClaim item = AllocationClaims.newAllocationClaim("code-796", "label-579");
        store.save(item);
        AllocationClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
