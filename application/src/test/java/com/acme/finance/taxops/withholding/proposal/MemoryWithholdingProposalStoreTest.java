package com.acme.finance.taxops.withholding.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingProposalStore store = WithholdingProposalStores.newMemoryWithholdingProposalStore();
        WithholdingProposal item = WithholdingProposals.newWithholdingProposal("code-238", "title-685");
        store.save(item);
        WithholdingProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
