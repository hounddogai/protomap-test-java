package com.acme.finance.investor.commitment.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryCommitmentAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryCommitmentAssignmentStore store = PrimaryCommitmentAssignmentStores.newMemoryPrimaryCommitmentAssignmentStore();
        PrimaryCommitmentAssignment item = PrimaryCommitmentAssignments.newPrimaryCommitmentAssignment("code-267", "label-422");
        store.save(item);
        PrimaryCommitmentAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
