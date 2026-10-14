package com.acme.finance.spendctl.policybreach.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedPolicyBreachOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedPolicyBreachOverrideStore store = BatchedPolicyBreachOverrideStores.newMemoryBatchedPolicyBreachOverrideStore();
        BatchedPolicyBreachOverride item = BatchedPolicyBreachOverrides.newBatchedPolicyBreachOverride("code-699", "title-903");
        store.save(item);
        BatchedPolicyBreachOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
