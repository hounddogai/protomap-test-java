package com.acme.finance.credit.rating.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyRatingProposalTest {
    @Test
    void startsInRequested() {
        LegacyRatingProposal item = LegacyRatingProposals.newLegacyRatingProposal("code-574", "name-225");
        assertEquals(LegacyRatingProposalStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        LegacyRatingProposal item = LegacyRatingProposals.newLegacyRatingProposal("code-574", "name-225");
        try {
            item.moveTo(LegacyRatingProposalStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyRatingProposalStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LegacyRatingProposal item = LegacyRatingProposals.newLegacyRatingProposal("code-574", "name-225");
        item.setStatus(LegacyRatingProposalStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyRatingProposalStatus.REQUESTED), "move");
    }
}
