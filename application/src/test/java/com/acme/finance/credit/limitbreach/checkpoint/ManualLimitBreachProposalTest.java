package com.acme.finance.credit.limitbreach.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualLimitBreachProposalTest {
    @Test
    void startsInDraft() {
        ManualLimitBreachProposal item = ManualLimitBreachProposals.newManualLimitBreachProposal("code-193", "label-810");
        assertEquals(ManualLimitBreachProposalStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        ManualLimitBreachProposal item = ManualLimitBreachProposals.newManualLimitBreachProposal("code-193", "label-810");
        try {
            item.moveTo(ManualLimitBreachProposalStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualLimitBreachProposalStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ManualLimitBreachProposal item = ManualLimitBreachProposals.newManualLimitBreachProposal("code-193", "label-810");
        item.setStatus(ManualLimitBreachProposalStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualLimitBreachProposalStatus.DRAFT), "move");
    }
}
