package com.acme.finance.fpna.scenario.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalScenarioProposalTest {
    @Test
    void startsInCreated() {
        RegionalScenarioProposal item = RegionalScenarioProposals.newRegionalScenarioProposal("code-744", "title-950");
        assertEquals(RegionalScenarioProposalStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RegionalScenarioProposal item = RegionalScenarioProposals.newRegionalScenarioProposal("code-744", "title-950");
        try {
            item.moveTo(RegionalScenarioProposalStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalScenarioProposalStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RegionalScenarioProposal item = RegionalScenarioProposals.newRegionalScenarioProposal("code-744", "title-950");
        item.setStatus(RegionalScenarioProposalStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalScenarioProposalStatus.CREATED), "move");
    }
}
