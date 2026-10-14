package com.acme.finance.leasing.paymentschedule.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentSchedulePreferenceTest {
    @Test
    void startsInRequested() {
        PaymentSchedulePreference item = PaymentSchedulePreferences.newPaymentSchedulePreference("code-525", "title-379");
        assertEquals(PaymentSchedulePreferenceStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        PaymentSchedulePreference item = PaymentSchedulePreferences.newPaymentSchedulePreference("code-525", "title-379");
        try {
            item.moveTo(PaymentSchedulePreferenceStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentSchedulePreferenceStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PaymentSchedulePreference item = PaymentSchedulePreferences.newPaymentSchedulePreference("code-525", "title-379");
        item.setStatus(PaymentSchedulePreferenceStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentSchedulePreferenceStatus.REQUESTED), "move");
    }
}
