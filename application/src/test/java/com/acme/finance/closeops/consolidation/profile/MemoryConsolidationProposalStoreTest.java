package com.acme.finance.closeops.consolidation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryConsolidationProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        ConsolidationProposalStore store = ConsolidationProposalStores.newMemoryConsolidationProposalStore();
        ConsolidationProposal item = ConsolidationProposals.newConsolidationProposal("code-266", "label-678");
        store.save(item);
        ConsolidationProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
