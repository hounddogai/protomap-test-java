package com.acme.finance.revrec.billing.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBillingProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        BillingProposalStore store = BillingProposalStores.newMemoryBillingProposalStore();
        BillingProposal item = BillingProposals.newBillingProposal("code-631", "title-513");
        store.save(item);
        BillingProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
