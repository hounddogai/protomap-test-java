package com.acme.finance.credit.rating.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyRatingProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyRatingProposalStore store = LegacyRatingProposalStores.newMemoryLegacyRatingProposalStore();
        LegacyRatingProposal item = LegacyRatingProposals.newLegacyRatingProposal("code-574", "name-225");
        store.save(item);
        LegacyRatingProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
