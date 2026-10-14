package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingLeaseProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingLeaseProposalStore store = PendingLeaseProposalStores.newMemoryPendingLeaseProposalStore();
        PendingLeaseProposal item = PendingLeaseProposals.newPendingLeaseProposal("code-61", "title-51");
        store.save(item);
        PendingLeaseProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
