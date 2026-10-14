package com.acme.finance.revrec.schedule.pendingschedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleProposalTest {
    @Test
    void startsInProposed() {
        ScheduleProposal item = ScheduleProposals.newScheduleProposal("code-91", "label-25");
        assertEquals(ScheduleProposalStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ScheduleProposal item = ScheduleProposals.newScheduleProposal("code-91", "label-25");
        try {
            item.moveTo(ScheduleProposalStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleProposalStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ScheduleProposal item = ScheduleProposals.newScheduleProposal("code-91", "label-25");
        item.setStatus(ScheduleProposalStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleProposalStatus.PROPOSED), "move");
    }
}
