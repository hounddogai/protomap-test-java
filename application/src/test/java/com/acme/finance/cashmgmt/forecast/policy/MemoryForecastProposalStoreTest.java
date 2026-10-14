package com.acme.finance.cashmgmt.forecast.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastProposalStore store = ForecastProposalStores.newMemoryForecastProposalStore();
        ForecastProposal item = ForecastProposals.newForecastProposal("code-49", "label-734");
        store.save(item);
        ForecastProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
