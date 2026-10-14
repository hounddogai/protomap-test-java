package com.acme.finance.credit.limitbreach.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualLimitBreachProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualLimitBreachProposalStore store = ManualLimitBreachProposalStores.newMemoryManualLimitBreachProposalStore();
        ManualLimitBreachProposal item = ManualLimitBreachProposals.newManualLimitBreachProposal("code-193", "label-810");
        store.save(item);
        ManualLimitBreachProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
