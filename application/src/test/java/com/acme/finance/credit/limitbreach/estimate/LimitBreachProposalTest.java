package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachProposalTest {
    @Test
    void startsInPlanned() {
        LimitBreachProposal item = LimitBreachProposals.newLimitBreachProposal("code-995", "name-652");
        assertEquals(LimitBreachProposalStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        LimitBreachProposal item = LimitBreachProposals.newLimitBreachProposal("code-995", "name-652");
        try {
            item.moveTo(LimitBreachProposalStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachProposalStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        LimitBreachProposal item = LimitBreachProposals.newLimitBreachProposal("code-995", "name-652");
        item.setStatus(LimitBreachProposalStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachProposalStatus.PLANNED), "move");
    }
}
