package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedPolicyBreachClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedPolicyBreachClaimStore store = CappedPolicyBreachClaimStores.newMemoryCappedPolicyBreachClaimStore();
        CappedPolicyBreachClaim item = CappedPolicyBreachClaims.newCappedPolicyBreachClaim("code-29", "title-487");
        store.save(item);
        CappedPolicyBreachClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
