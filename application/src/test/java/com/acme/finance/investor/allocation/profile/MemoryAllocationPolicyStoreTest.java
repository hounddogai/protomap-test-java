package com.acme.finance.investor.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationPolicyStore store = AllocationPolicyStores.newMemoryAllocationPolicyStore();
        AllocationPolicy item = AllocationPolicies.newAllocationPolicy("code-157", "label-547");
        store.save(item);
        AllocationPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
