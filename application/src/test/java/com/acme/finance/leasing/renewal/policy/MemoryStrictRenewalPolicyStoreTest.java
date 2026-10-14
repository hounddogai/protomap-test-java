package com.acme.finance.leasing.renewal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictRenewalPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictRenewalPolicyStore store = StrictRenewalPolicyStores.newMemoryStrictRenewalPolicyStore();
        StrictRenewalPolicy item = StrictRenewalPolicies.newStrictRenewalPolicy("code-168", "title-214");
        store.save(item);
        StrictRenewalPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
