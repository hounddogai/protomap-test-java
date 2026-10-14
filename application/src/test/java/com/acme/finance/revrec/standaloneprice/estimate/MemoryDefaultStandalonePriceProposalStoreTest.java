package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultStandalonePriceProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultStandalonePriceProposalStore store = DefaultStandalonePriceProposalStores.newMemoryDefaultStandalonePriceProposalStore();
        DefaultStandalonePriceProposal item = DefaultStandalonePriceProposals.newDefaultStandalonePriceProposal("code-761", "label-16");
        store.save(item);
        DefaultStandalonePriceProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
