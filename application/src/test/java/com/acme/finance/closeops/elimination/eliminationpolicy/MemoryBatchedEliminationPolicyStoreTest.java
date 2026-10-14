package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedEliminationPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedEliminationPolicyStore store = BatchedEliminationPolicyStores.newMemoryBatchedEliminationPolicyStore();
        BatchedEliminationPolicy item = BatchedEliminationPolicies.newBatchedEliminationPolicy("code-560", "label-627");
        store.save(item);
        BatchedEliminationPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
