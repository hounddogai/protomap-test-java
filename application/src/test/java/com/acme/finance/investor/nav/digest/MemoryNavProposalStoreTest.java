package com.acme.finance.investor.nav.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNavProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        NavProposalStore store = NavProposalStores.newMemoryNavProposalStore();
        NavProposal item = NavProposals.newNavProposal("code-53", "title-411");
        store.save(item);
        NavProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
