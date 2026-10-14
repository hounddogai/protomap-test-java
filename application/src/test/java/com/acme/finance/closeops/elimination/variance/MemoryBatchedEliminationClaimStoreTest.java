package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedEliminationClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedEliminationClaimStore store = BatchedEliminationClaimStores.newMemoryBatchedEliminationClaimStore();
        BatchedEliminationClaim item = BatchedEliminationClaims.newBatchedEliminationClaim("code-347", "label-137");
        store.save(item);
        BatchedEliminationClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
