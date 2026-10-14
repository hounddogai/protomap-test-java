package com.acme.finance.leasing.renewal.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRenewalPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        RenewalPolicyStore store = RenewalPolicyStores.newMemoryRenewalPolicyStore();
        RenewalPolicy item = RenewalPolicies.newRenewalPolicy("code-11", "name-537");
        store.save(item);
        RenewalPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
