package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingProposalTest {
    @Test
    void startsInCreated() {
        RatingProposal item = RatingProposals.newRatingProposal("code-9", "name-216");
        assertEquals(RatingProposalStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RatingProposal item = RatingProposals.newRatingProposal("code-9", "name-216");
        try {
            item.moveTo(RatingProposalStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingProposalStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RatingProposal item = RatingProposals.newRatingProposal("code-9", "name-216");
        item.setStatus(RatingProposalStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingProposalStatus.CREATED), "move");
    }
}
