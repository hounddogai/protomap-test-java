package com.acme.finance.regreport.statutoryreturn.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnProposalTest {
    @Test
    void startsInOpen() {
        StatutoryReturnProposal item = StatutoryReturnProposals.newStatutoryReturnProposal("code-880", "title-762");
        assertEquals(StatutoryReturnProposalStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        StatutoryReturnProposal item = StatutoryReturnProposals.newStatutoryReturnProposal("code-880", "title-762");
        try {
            item.moveTo(StatutoryReturnProposalStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnProposalStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        StatutoryReturnProposal item = StatutoryReturnProposals.newStatutoryReturnProposal("code-880", "title-762");
        item.setStatus(StatutoryReturnProposalStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnProposalStatus.OPEN), "move");
    }
}
