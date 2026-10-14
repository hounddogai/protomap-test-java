package com.acme.finance.leasing.paymentschedule.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalPaymentScheduleProposalTest {
    @Test
    void startsInNew() {
        RegionalPaymentScheduleProposal item = RegionalPaymentScheduleProposals.newRegionalPaymentScheduleProposal("code-347", "name-18");
        assertEquals(RegionalPaymentScheduleProposalStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        RegionalPaymentScheduleProposal item = RegionalPaymentScheduleProposals.newRegionalPaymentScheduleProposal("code-347", "name-18");
        try {
            item.moveTo(RegionalPaymentScheduleProposalStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalPaymentScheduleProposalStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RegionalPaymentScheduleProposal item = RegionalPaymentScheduleProposals.newRegionalPaymentScheduleProposal("code-347", "name-18");
        item.setStatus(RegionalPaymentScheduleProposalStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalPaymentScheduleProposalStatus.NEW), "move");
    }
}
