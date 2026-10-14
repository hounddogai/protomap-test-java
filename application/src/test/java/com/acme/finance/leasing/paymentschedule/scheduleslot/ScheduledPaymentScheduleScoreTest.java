package com.acme.finance.leasing.paymentschedule.scheduleslot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPaymentScheduleScoreTest {
    @Test
    void startsInDraft() {
        ScheduledPaymentScheduleScore item = ScheduledPaymentScheduleScores.newScheduledPaymentScheduleScore("code-861", "name-743");
        assertEquals(ScheduledPaymentScheduleScoreStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        ScheduledPaymentScheduleScore item = ScheduledPaymentScheduleScores.newScheduledPaymentScheduleScore("code-861", "name-743");
        try {
            item.moveTo(ScheduledPaymentScheduleScoreStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledPaymentScheduleScoreStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ScheduledPaymentScheduleScore item = ScheduledPaymentScheduleScores.newScheduledPaymentScheduleScore("code-861", "name-743");
        item.setStatus(ScheduledPaymentScheduleScoreStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledPaymentScheduleScoreStatus.DRAFT), "move");
    }
}
