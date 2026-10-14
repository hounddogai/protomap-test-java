package com.acme.finance.leasing.paymentschedule.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingPaymentScheduleOverrideTest {
    @Test
    void startsInDraft() {
        RollingPaymentScheduleOverride item = RollingPaymentScheduleOverrides.newRollingPaymentScheduleOverride("code-296", "title-652");
        assertEquals(RollingPaymentScheduleOverrideStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        RollingPaymentScheduleOverride item = RollingPaymentScheduleOverrides.newRollingPaymentScheduleOverride("code-296", "title-652");
        try {
            item.moveTo(RollingPaymentScheduleOverrideStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingPaymentScheduleOverrideStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RollingPaymentScheduleOverride item = RollingPaymentScheduleOverrides.newRollingPaymentScheduleOverride("code-296", "title-652");
        item.setStatus(RollingPaymentScheduleOverrideStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingPaymentScheduleOverrideStatus.DRAFT), "move");
    }
}
