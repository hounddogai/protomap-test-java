package com.acme.finance.investor.distribution.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryDistributionProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryDistributionProposalStore store = PrimaryDistributionProposalStores.newMemoryPrimaryDistributionProposalStore();
        PrimaryDistributionProposal item = PrimaryDistributionProposals.newPrimaryDistributionProposal("code-98", "title-973");
        store.save(item);
        PrimaryDistributionProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
