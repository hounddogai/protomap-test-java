package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryEliminationClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        EliminationClaimStore store = EliminationClaimStores.newMemoryEliminationClaimStore();
        EliminationClaim item = EliminationClaims.newEliminationClaim("code-773", "title-818");
        store.save(item);
        EliminationClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
