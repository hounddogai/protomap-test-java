package com.acme.finance.revrec.schedule.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleAgreementTest {
    @Test
    void startsInIdle() {
        ScheduleAgreement item = ScheduleAgreements.newScheduleAgreement("code-925", "label-779");
        assertEquals(ScheduleAgreementStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ScheduleAgreement item = ScheduleAgreements.newScheduleAgreement("code-925", "label-779");
        try {
            item.moveTo(ScheduleAgreementStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleAgreementStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ScheduleAgreement item = ScheduleAgreements.newScheduleAgreement("code-925", "label-779");
        item.setStatus(ScheduleAgreementStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleAgreementStatus.IDLE), "move");
    }
}
