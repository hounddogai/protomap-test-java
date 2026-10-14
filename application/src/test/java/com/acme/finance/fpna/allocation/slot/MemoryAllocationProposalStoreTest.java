package com.acme.finance.fpna.allocation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationProposalStore store = AllocationProposalStores.newMemoryAllocationProposalStore();
        AllocationProposal item = AllocationProposals.newAllocationProposal("code-810", "name-154");
        store.save(item);
        AllocationProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
