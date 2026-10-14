package com.acme.finance.leasing.paymentschedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptivePaymentScheduleScoreTest {
    @Test
    void startsInCreated() {
        AdaptivePaymentScheduleScore item = AdaptivePaymentScheduleScores.newAdaptivePaymentScheduleScore("code-651", "title-930");
        assertEquals(AdaptivePaymentScheduleScoreStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        AdaptivePaymentScheduleScore item = AdaptivePaymentScheduleScores.newAdaptivePaymentScheduleScore("code-651", "title-930");
        try {
            item.moveTo(AdaptivePaymentScheduleScoreStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptivePaymentScheduleScoreStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AdaptivePaymentScheduleScore item = AdaptivePaymentScheduleScores.newAdaptivePaymentScheduleScore("code-651", "title-930");
        item.setStatus(AdaptivePaymentScheduleScoreStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptivePaymentScheduleScoreStatus.CREATED), "move");
    }
}
