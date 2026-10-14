package com.acme.finance.investor.nav.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNavClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        NavClaimStore store = NavClaimStores.newMemoryNavClaimStore();
        NavClaim item = NavClaims.newNavClaim("code-895", "name-390");
        store.save(item);
        NavClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
