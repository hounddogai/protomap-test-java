package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxReturnProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxReturnProposalStore store = TaxReturnProposalStores.newMemoryTaxReturnProposalStore();
        TaxReturnProposal item = TaxReturnProposals.newTaxReturnProposal("code-94", "name-421");
        store.save(item);
        TaxReturnProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
