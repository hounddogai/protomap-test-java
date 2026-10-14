package com.acme.finance.investor.fund.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        FundProposalStore store = FundProposalStores.newMemoryFundProposalStore();
        FundProposal item = FundProposals.newFundProposal("code-892", "name-770");
        store.save(item);
        FundProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
