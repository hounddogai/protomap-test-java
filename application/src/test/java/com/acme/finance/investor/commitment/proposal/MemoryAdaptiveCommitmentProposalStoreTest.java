package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveCommitmentProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveCommitmentProposalStore store = AdaptiveCommitmentProposalStores.newMemoryAdaptiveCommitmentProposalStore();
        AdaptiveCommitmentProposal item = AdaptiveCommitmentProposals.newAdaptiveCommitmentProposal("code-884", "label-289");
        store.save(item);
        AdaptiveCommitmentProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
