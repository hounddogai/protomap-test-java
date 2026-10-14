package com.acme.finance.fpna.allocation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingAllocationProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingAllocationProposalStore store = PendingAllocationProposalStores.newMemoryPendingAllocationProposalStore();
        PendingAllocationProposal item = PendingAllocationProposals.newPendingAllocationProposal("code-380", "title-970");
        store.save(item);
        PendingAllocationProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
