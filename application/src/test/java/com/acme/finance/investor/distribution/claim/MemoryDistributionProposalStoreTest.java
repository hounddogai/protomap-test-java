package com.acme.finance.investor.distribution.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionProposalStore store = DistributionProposalStores.newMemoryDistributionProposalStore();
        DistributionProposal item = DistributionProposals.newDistributionProposal("code-148", "name-114");
        store.save(item);
        DistributionProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
