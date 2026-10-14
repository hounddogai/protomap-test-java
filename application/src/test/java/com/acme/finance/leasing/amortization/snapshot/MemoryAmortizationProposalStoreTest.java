package com.acme.finance.leasing.amortization.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAmortizationProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        AmortizationProposalStore store = AmortizationProposalStores.newMemoryAmortizationProposalStore();
        AmortizationProposal item = AmortizationProposals.newAmortizationProposal("code-926", "label-690");
        store.save(item);
        AmortizationProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
