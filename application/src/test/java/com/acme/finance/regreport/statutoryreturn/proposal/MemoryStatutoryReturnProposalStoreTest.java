package com.acme.finance.regreport.statutoryreturn.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStatutoryReturnProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        StatutoryReturnProposalStore store = StatutoryReturnProposalStores.newMemoryStatutoryReturnProposalStore();
        StatutoryReturnProposal item = StatutoryReturnProposals.newStatutoryReturnProposal("code-880", "title-762");
        store.save(item);
        StatutoryReturnProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
