package com.acme.finance.taxops.withholding.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingProposalTest {
    @Test
    void startsInPlanned() {
        WithholdingProposal item = WithholdingProposals.newWithholdingProposal("code-238", "title-685");
        assertEquals(WithholdingProposalStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        WithholdingProposal item = WithholdingProposals.newWithholdingProposal("code-238", "title-685");
        try {
            item.moveTo(WithholdingProposalStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WithholdingProposalStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        WithholdingProposal item = WithholdingProposals.newWithholdingProposal("code-238", "title-685");
        item.setStatus(WithholdingProposalStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WithholdingProposalStatus.PLANNED), "move");
    }
}
