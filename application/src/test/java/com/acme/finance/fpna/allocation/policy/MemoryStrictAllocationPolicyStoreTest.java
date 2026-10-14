package com.acme.finance.fpna.allocation.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictAllocationPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictAllocationPolicyStore store = StrictAllocationPolicyStores.newMemoryStrictAllocationPolicyStore();
        StrictAllocationPolicy item = StrictAllocationPolicies.newStrictAllocationPolicy("code-900", "name-967");
        store.save(item);
        StrictAllocationPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
