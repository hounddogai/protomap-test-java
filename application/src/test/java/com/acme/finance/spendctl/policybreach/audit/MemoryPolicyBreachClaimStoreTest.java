package com.acme.finance.spendctl.policybreach.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPolicyBreachClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        PolicyBreachClaimStore store = PolicyBreachClaimStores.newMemoryPolicyBreachClaimStore();
        PolicyBreachClaim item = PolicyBreachClaims.newPolicyBreachClaim("code-793", "title-781");
        store.save(item);
        PolicyBreachClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
