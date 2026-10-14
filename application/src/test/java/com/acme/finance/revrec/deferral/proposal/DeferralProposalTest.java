package com.acme.finance.revrec.deferral.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralProposalTest {
    @Test
    void startsInPlanned() {
        DeferralProposal item = DeferralProposals.newDeferralProposal("code-391", "name-791");
        assertEquals(DeferralProposalStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        DeferralProposal item = DeferralProposals.newDeferralProposal("code-391", "name-791");
        try {
            item.moveTo(DeferralProposalStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralProposalStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        DeferralProposal item = DeferralProposals.newDeferralProposal("code-391", "name-791");
        item.setStatus(DeferralProposalStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralProposalStatus.PLANNED), "move");
    }
}
