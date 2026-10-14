package com.acme.finance.leasing.paymentschedule.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleManifestTest {
    @Test
    void startsInOpen() {
        PaymentScheduleManifest item = PaymentScheduleManifests.newPaymentScheduleManifest("code-197", "label-461");
        assertEquals(PaymentScheduleManifestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        PaymentScheduleManifest item = PaymentScheduleManifests.newPaymentScheduleManifest("code-197", "label-461");
        try {
            item.moveTo(PaymentScheduleManifestStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleManifestStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PaymentScheduleManifest item = PaymentScheduleManifests.newPaymentScheduleManifest("code-197", "label-461");
        item.setStatus(PaymentScheduleManifestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleManifestStatus.OPEN), "move");
    }
}
