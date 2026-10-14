package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleRecordTest {
    @Test
    void startsInRequested() {
        PaymentScheduleRecord item = PaymentScheduleRecords.newPaymentScheduleRecord("code-216", "label-137");
        assertEquals(PaymentScheduleRecordStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        PaymentScheduleRecord item = PaymentScheduleRecords.newPaymentScheduleRecord("code-216", "label-137");
        try {
            item.moveTo(PaymentScheduleRecordStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleRecordStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        PaymentScheduleRecord item = PaymentScheduleRecords.newPaymentScheduleRecord("code-216", "label-137");
        item.setStatus(PaymentScheduleRecordStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleRecordStatus.REQUESTED), "move");
    }
}
