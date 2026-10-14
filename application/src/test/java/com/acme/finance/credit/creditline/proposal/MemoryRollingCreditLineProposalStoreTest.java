package com.acme.finance.credit.creditline.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingCreditLineProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingCreditLineProposalStore store = RollingCreditLineProposalStores.newMemoryRollingCreditLineProposalStore();
        RollingCreditLineProposal item = RollingCreditLineProposals.newRollingCreditLineProposal("code-857", "title-572");
        store.save(item);
        RollingCreditLineProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
