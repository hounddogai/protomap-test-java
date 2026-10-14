package com.acme.finance.credit.creditline.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineProposalTest {
    @Test
    void startsInPlanned() {
        CreditLineProposal item = CreditLineProposals.newCreditLineProposal("code-913", "title-618");
        assertEquals(CreditLineProposalStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        CreditLineProposal item = CreditLineProposals.newCreditLineProposal("code-913", "title-618");
        try {
            item.moveTo(CreditLineProposalStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineProposalStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        CreditLineProposal item = CreditLineProposals.newCreditLineProposal("code-913", "title-618");
        item.setStatus(CreditLineProposalStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineProposalStatus.PLANNED), "move");
    }
}
