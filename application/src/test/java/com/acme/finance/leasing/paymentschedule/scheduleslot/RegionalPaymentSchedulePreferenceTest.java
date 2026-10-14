package com.acme.finance.leasing.paymentschedule.scheduleslot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalPaymentSchedulePreferenceTest {
    @Test
    void startsInDraft() {
        RegionalPaymentSchedulePreference item = RegionalPaymentSchedulePreferences.newRegionalPaymentSchedulePreference("code-451", "title-415");
        assertEquals(RegionalPaymentSchedulePreferenceStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        RegionalPaymentSchedulePreference item = RegionalPaymentSchedulePreferences.newRegionalPaymentSchedulePreference("code-451", "title-415");
        try {
            item.moveTo(RegionalPaymentSchedulePreferenceStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalPaymentSchedulePreferenceStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RegionalPaymentSchedulePreference item = RegionalPaymentSchedulePreferences.newRegionalPaymentSchedulePreference("code-451", "title-415");
        item.setStatus(RegionalPaymentSchedulePreferenceStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalPaymentSchedulePreferenceStatus.DRAFT), "move");
    }
}
