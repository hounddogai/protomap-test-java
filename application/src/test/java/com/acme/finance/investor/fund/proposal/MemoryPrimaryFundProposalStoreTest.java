package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryFundProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryFundProposalStore store = PrimaryFundProposalStores.newMemoryPrimaryFundProposalStore();
        PrimaryFundProposal item = PrimaryFundProposals.newPrimaryFundProposal("code-291", "title-499");
        store.save(item);
        PrimaryFundProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
