package com.acme.finance.leasing.renewal.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedRenewalProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedRenewalProposalStore store = BatchedRenewalProposalStores.newMemoryBatchedRenewalProposalStore();
        BatchedRenewalProposal item = BatchedRenewalProposals.newBatchedRenewalProposal("code-768", "title-156");
        store.save(item);
        BatchedRenewalProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
