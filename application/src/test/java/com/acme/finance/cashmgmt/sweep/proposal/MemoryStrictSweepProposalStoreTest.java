package com.acme.finance.cashmgmt.sweep.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictSweepProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictSweepProposalStore store = StrictSweepProposalStores.newMemoryStrictSweepProposalStore();
        StrictSweepProposal item = StrictSweepProposals.newStrictSweepProposal("code-539", "title-361");
        store.save(item);
        StrictSweepProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
