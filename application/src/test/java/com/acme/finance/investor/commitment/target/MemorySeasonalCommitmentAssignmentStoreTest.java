package com.acme.finance.investor.commitment.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalCommitmentAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalCommitmentAssignmentStore store = SeasonalCommitmentAssignmentStores.newMemorySeasonalCommitmentAssignmentStore();
        SeasonalCommitmentAssignment item = SeasonalCommitmentAssignments.newSeasonalCommitmentAssignment("code-164", "title-430");
        store.save(item);
        SeasonalCommitmentAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
