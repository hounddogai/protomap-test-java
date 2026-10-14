package com.acme.finance.credit.covenant.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantClaimStore store = CovenantClaimStores.newMemoryCovenantClaimStore();
        CovenantClaim item = CovenantClaims.newCovenantClaim("code-280", "label-947");
        store.save(item);
        CovenantClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
