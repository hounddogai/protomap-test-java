package com.acme.finance.credit.limitbreach.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLimitBreachClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        LimitBreachClaimStore store = LimitBreachClaimStores.newMemoryLimitBreachClaimStore();
        LimitBreachClaim item = LimitBreachClaims.newLimitBreachClaim("code-849", "name-256");
        store.save(item);
        LimitBreachClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
