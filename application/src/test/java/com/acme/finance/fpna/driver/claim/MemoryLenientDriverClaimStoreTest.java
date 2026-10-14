package com.acme.finance.fpna.driver.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientDriverClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientDriverClaimStore store = LenientDriverClaimStores.newMemoryLenientDriverClaimStore();
        LenientDriverClaim item = LenientDriverClaims.newLenientDriverClaim("code-298", "title-893");
        store.save(item);
        LenientDriverClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
