package com.acme.finance.leasing.renewal.renewalproposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalRenewalProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalRenewalProposalStore store = GlobalRenewalProposalStores.newMemoryGlobalRenewalProposalStore();
        GlobalRenewalProposal item = GlobalRenewalProposals.newGlobalRenewalProposal("code-478", "name-602");
        store.save(item);
        GlobalRenewalProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
