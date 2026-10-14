package com.acme.finance.revrec.standaloneprice.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceProposalTest {
    @Test
    void startsInCreated() {
        StandalonePriceProposal item = StandalonePriceProposals.newStandalonePriceProposal("code-466", "name-401");
        assertEquals(StandalonePriceProposalStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        StandalonePriceProposal item = StandalonePriceProposals.newStandalonePriceProposal("code-466", "name-401");
        try {
            item.moveTo(StandalonePriceProposalStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceProposalStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StandalonePriceProposal item = StandalonePriceProposals.newStandalonePriceProposal("code-466", "name-401");
        item.setStatus(StandalonePriceProposalStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceProposalStatus.CREATED), "move");
    }
}
