package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualPolicyStore store = AccrualPolicyStores.newMemoryAccrualPolicyStore();
        AccrualPolicy item = AccrualPolicies.newAccrualPolicy("code-155", "title-33");
        store.save(item);
        AccrualPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
