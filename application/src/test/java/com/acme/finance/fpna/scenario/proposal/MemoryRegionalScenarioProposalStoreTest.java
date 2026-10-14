package com.acme.finance.fpna.scenario.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalScenarioProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalScenarioProposalStore store = RegionalScenarioProposalStores.newMemoryRegionalScenarioProposalStore();
        RegionalScenarioProposal item = RegionalScenarioProposals.newRegionalScenarioProposal("code-744", "title-950");
        store.save(item);
        RegionalScenarioProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
