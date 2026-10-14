package com.acme.finance.investor.nav.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNavPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        NavPolicyStore store = NavPolicyStores.newMemoryNavPolicyStore();
        NavPolicy item = NavPolicies.newNavPolicy("code-572", "name-321");
        store.save(item);
        NavPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
