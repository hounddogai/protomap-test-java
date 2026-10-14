package com.acme.finance.credit.creditline.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCreditLineProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        CreditLineProposalStore store = CreditLineProposalStores.newMemoryCreditLineProposalStore();
        CreditLineProposal item = CreditLineProposals.newCreditLineProposal("code-913", "title-618");
        store.save(item);
        CreditLineProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
