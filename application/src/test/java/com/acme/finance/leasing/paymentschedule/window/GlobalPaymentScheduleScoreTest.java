package com.acme.finance.leasing.paymentschedule.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPaymentScheduleScoreTest {
    @Test
    void startsInIdle() {
        GlobalPaymentScheduleScore item = GlobalPaymentScheduleScores.newGlobalPaymentScheduleScore("code-245", "label-415");
        assertEquals(GlobalPaymentScheduleScoreStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        GlobalPaymentScheduleScore item = GlobalPaymentScheduleScores.newGlobalPaymentScheduleScore("code-245", "label-415");
        try {
            item.moveTo(GlobalPaymentScheduleScoreStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalPaymentScheduleScoreStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        GlobalPaymentScheduleScore item = GlobalPaymentScheduleScores.newGlobalPaymentScheduleScore("code-245", "label-415");
        item.setStatus(GlobalPaymentScheduleScoreStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalPaymentScheduleScoreStatus.IDLE), "move");
    }
}
