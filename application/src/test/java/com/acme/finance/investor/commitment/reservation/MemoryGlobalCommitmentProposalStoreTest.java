package com.acme.finance.investor.commitment.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalCommitmentProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalCommitmentProposalStore store = GlobalCommitmentProposalStores.newMemoryGlobalCommitmentProposalStore();
        GlobalCommitmentProposal item = GlobalCommitmentProposals.newGlobalCommitmentProposal("code-134", "title-119");
        store.save(item);
        GlobalCommitmentProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
