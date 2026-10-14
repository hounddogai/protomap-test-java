package com.acme.finance.investor.commitment.commitmenttarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedCommitmentTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedCommitmentTargetStore store = BatchedCommitmentTargetStores.newMemoryBatchedCommitmentTargetStore();
        BatchedCommitmentTarget item = BatchedCommitmentTargets.newBatchedCommitmentTarget("code-259", "title-468");
        store.save(item);
        BatchedCommitmentTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
