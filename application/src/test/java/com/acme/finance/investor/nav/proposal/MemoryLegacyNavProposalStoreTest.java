package com.acme.finance.investor.nav.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyNavProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyNavProposalStore store = LegacyNavProposalStores.newMemoryLegacyNavProposalStore();
        LegacyNavProposal item = LegacyNavProposals.newLegacyNavProposal("code-774", "label-343");
        store.save(item);
        LegacyNavProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
