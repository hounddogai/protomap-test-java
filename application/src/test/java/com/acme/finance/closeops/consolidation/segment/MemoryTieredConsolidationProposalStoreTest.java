package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredConsolidationProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredConsolidationProposalStore store = TieredConsolidationProposalStores.newMemoryTieredConsolidationProposalStore();
        TieredConsolidationProposal item = TieredConsolidationProposals.newTieredConsolidationProposal("code-853", "name-608");
        store.save(item);
        TieredConsolidationProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
