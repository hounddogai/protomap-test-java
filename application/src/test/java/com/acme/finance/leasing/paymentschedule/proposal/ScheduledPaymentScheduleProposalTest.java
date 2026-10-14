package com.acme.finance.leasing.paymentschedule.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPaymentScheduleProposalTest {
    @Test
    void startsInIdle() {
        ScheduledPaymentScheduleProposal item = ScheduledPaymentScheduleProposals.newScheduledPaymentScheduleProposal("code-409", "name-476");
        assertEquals(ScheduledPaymentScheduleProposalStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        ScheduledPaymentScheduleProposal item = ScheduledPaymentScheduleProposals.newScheduledPaymentScheduleProposal("code-409", "name-476");
        try {
            item.moveTo(ScheduledPaymentScheduleProposalStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledPaymentScheduleProposalStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ScheduledPaymentScheduleProposal item = ScheduledPaymentScheduleProposals.newScheduledPaymentScheduleProposal("code-409", "name-476");
        item.setStatus(ScheduledPaymentScheduleProposalStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledPaymentScheduleProposalStatus.IDLE), "move");
    }
}
