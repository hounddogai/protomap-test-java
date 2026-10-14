package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNexusProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        NexusProposalStore store = NexusProposalStores.newMemoryNexusProposalStore();
        NexusProposal item = NexusProposals.newNexusProposal("code-846", "title-26");
        store.save(item);
        NexusProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
