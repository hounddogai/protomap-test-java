package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingPolicyStore store = WithholdingPolicyStores.newMemoryWithholdingPolicyStore();
        WithholdingPolicy item = WithholdingPolicies.newWithholdingPolicy("code-734", "label-590");
        store.save(item);
        WithholdingPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
