package com.acme.finance.investor.distribution.distributionsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingDistributionProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingDistributionProposalStore store = PendingDistributionProposalStores.newMemoryPendingDistributionProposalStore();
        PendingDistributionProposal item = PendingDistributionProposals.newPendingDistributionProposal("code-691", "title-821");
        store.save(item);
        PendingDistributionProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
