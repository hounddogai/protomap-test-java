package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCommitmentTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        CommitmentTargetStore store = CommitmentTargetStores.newMemoryCommitmentTargetStore();
        CommitmentTarget item = CommitmentTargets.newCommitmentTarget("code-718", "title-416");
        store.save(item);
        CommitmentTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
