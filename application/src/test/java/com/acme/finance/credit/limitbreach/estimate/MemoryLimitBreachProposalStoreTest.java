package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLimitBreachProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        LimitBreachProposalStore store = LimitBreachProposalStores.newMemoryLimitBreachProposalStore();
        LimitBreachProposal item = LimitBreachProposals.newLimitBreachProposal("code-995", "name-652");
        store.save(item);
        LimitBreachProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
