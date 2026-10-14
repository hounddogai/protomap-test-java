package com.acme.finance.investor.commitment.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCommitmentAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        CommitmentAssignmentStore store = CommitmentAssignmentStores.newMemoryCommitmentAssignmentStore();
        CommitmentAssignment item = CommitmentAssignments.newCommitmentAssignment("code-68", "label-557");
        store.save(item);
        CommitmentAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
