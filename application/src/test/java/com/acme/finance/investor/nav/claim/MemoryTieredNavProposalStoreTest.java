package com.acme.finance.investor.nav.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredNavProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredNavProposalStore store = TieredNavProposalStores.newMemoryTieredNavProposalStore();
        TieredNavProposal item = TieredNavProposals.newTieredNavProposal("code-728", "name-901");
        store.save(item);
        TieredNavProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
