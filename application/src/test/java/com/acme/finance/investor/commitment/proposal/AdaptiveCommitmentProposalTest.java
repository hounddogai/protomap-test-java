package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCommitmentProposalTest {
    @Test
    void startsInPlanned() {
        AdaptiveCommitmentProposal item = AdaptiveCommitmentProposals.newAdaptiveCommitmentProposal("code-884", "label-289");
        assertEquals(AdaptiveCommitmentProposalStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        AdaptiveCommitmentProposal item = AdaptiveCommitmentProposals.newAdaptiveCommitmentProposal("code-884", "label-289");
        try {
            item.moveTo(AdaptiveCommitmentProposalStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveCommitmentProposalStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AdaptiveCommitmentProposal item = AdaptiveCommitmentProposals.newAdaptiveCommitmentProposal("code-884", "label-289");
        item.setStatus(AdaptiveCommitmentProposalStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveCommitmentProposalStatus.PLANNED), "move");
    }
}
