package com.acme.finance.closeops.elimination.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedEliminationClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedEliminationClaimStore store = CappedEliminationClaimStores.newMemoryCappedEliminationClaimStore();
        CappedEliminationClaim item = CappedEliminationClaims.newCappedEliminationClaim("code-59", "title-993");
        store.save(item);
        CappedEliminationClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
