package com.acme.finance.leasing.renewal.renewalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackRenewalPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackRenewalPolicyStore store = FallbackRenewalPolicyStores.newMemoryFallbackRenewalPolicyStore();
        FallbackRenewalPolicy item = FallbackRenewalPolicies.newFallbackRenewalPolicy("code-526", "label-572");
        store.save(item);
        FallbackRenewalPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
