package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralProposalStore store = DeferralProposalStores.newMemoryDeferralProposalStore();
        DeferralProposal item = DeferralProposals.newDeferralProposal("code-391", "name-791");
        store.save(item);
        DeferralProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
