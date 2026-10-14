package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictSpendLimitProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictSpendLimitProposalStore store = StrictSpendLimitProposalStores.newMemoryStrictSpendLimitProposalStore();
        StrictSpendLimitProposal item = StrictSpendLimitProposals.newStrictSpendLimitProposal("code-265", "title-889");
        store.save(item);
        StrictSpendLimitProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
