package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachAllocationStore store = PolicyBreachAllocationStores.newMemoryPolicyBreachAllocationStore();
        PolicyBreachAllocation item = PolicyBreachAllocations.newPolicyBreachAllocation("code-54", "title-752");
        store.save(item);
        PolicyBreachAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
