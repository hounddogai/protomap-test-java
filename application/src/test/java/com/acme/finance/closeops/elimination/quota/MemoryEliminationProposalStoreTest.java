package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryEliminationProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        EliminationProposalStore store = EliminationProposalStores.newMemoryEliminationProposalStore();
        EliminationProposal item = EliminationProposals.newEliminationProposal("code-447", "name-478");
        store.save(item);
        EliminationProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
