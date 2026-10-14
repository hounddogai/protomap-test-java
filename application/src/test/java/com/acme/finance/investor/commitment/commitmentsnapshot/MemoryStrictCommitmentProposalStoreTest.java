package com.acme.finance.investor.commitment.commitmentsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictCommitmentProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictCommitmentProposalStore store = StrictCommitmentProposalStores.newMemoryStrictCommitmentProposalStore();
        StrictCommitmentProposal item = StrictCommitmentProposals.newStrictCommitmentProposal("code-480", "label-932");
        store.save(item);
        StrictCommitmentProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
