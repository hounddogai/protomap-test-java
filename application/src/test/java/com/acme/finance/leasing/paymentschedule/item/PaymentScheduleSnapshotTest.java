package com.acme.finance.leasing.paymentschedule.item;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleSnapshotTest {
    @Test
    void startsInOpen() {
        PaymentScheduleSnapshot item = PaymentScheduleSnapshots.newPaymentScheduleSnapshot("code-713", "label-39");
        assertEquals(PaymentScheduleSnapshotStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        PaymentScheduleSnapshot item = PaymentScheduleSnapshots.newPaymentScheduleSnapshot("code-713", "label-39");
        try {
            item.moveTo(PaymentScheduleSnapshotStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleSnapshotStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PaymentScheduleSnapshot item = PaymentScheduleSnapshots.newPaymentScheduleSnapshot("code-713", "label-39");
        item.setStatus(PaymentScheduleSnapshotStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleSnapshotStatus.OPEN), "move");
    }
}
