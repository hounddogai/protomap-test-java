package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultStandalonePriceProposalTest {
    @Test
    void startsInOpen() {
        DefaultStandalonePriceProposal item = DefaultStandalonePriceProposals.newDefaultStandalonePriceProposal("code-761", "label-16");
        assertEquals(DefaultStandalonePriceProposalStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        DefaultStandalonePriceProposal item = DefaultStandalonePriceProposals.newDefaultStandalonePriceProposal("code-761", "label-16");
        try {
            item.moveTo(DefaultStandalonePriceProposalStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultStandalonePriceProposalStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        DefaultStandalonePriceProposal item = DefaultStandalonePriceProposals.newDefaultStandalonePriceProposal("code-761", "label-16");
        item.setStatus(DefaultStandalonePriceProposalStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultStandalonePriceProposalStatus.OPEN), "move");
    }
}
