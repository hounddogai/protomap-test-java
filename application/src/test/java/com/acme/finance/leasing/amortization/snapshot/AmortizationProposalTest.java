package com.acme.finance.leasing.amortization.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationProposalTest {
    @Test
    void startsInDraft() {
        AmortizationProposal item = AmortizationProposals.newAmortizationProposal("code-926", "label-690");
        assertEquals(AmortizationProposalStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        AmortizationProposal item = AmortizationProposals.newAmortizationProposal("code-926", "label-690");
        try {
            item.moveTo(AmortizationProposalStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationProposalStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AmortizationProposal item = AmortizationProposals.newAmortizationProposal("code-926", "label-690");
        item.setStatus(AmortizationProposalStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationProposalStatus.DRAFT), "move");
    }
}
