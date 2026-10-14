package com.acme.finance.leasing.paymentschedule.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PaymentScheduleCheckpointTest {
    @Test
    void startsInOpen() {
        PaymentScheduleCheckpoint item = PaymentScheduleCheckpoints.newPaymentScheduleCheckpoint("code-964", "title-949");
        assertEquals(PaymentScheduleCheckpointStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        PaymentScheduleCheckpoint item = PaymentScheduleCheckpoints.newPaymentScheduleCheckpoint("code-964", "title-949");
        try {
            item.moveTo(PaymentScheduleCheckpointStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PaymentScheduleCheckpointStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PaymentScheduleCheckpoint item = PaymentScheduleCheckpoints.newPaymentScheduleCheckpoint("code-964", "title-949");
        item.setStatus(PaymentScheduleCheckpointStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PaymentScheduleCheckpointStatus.OPEN), "move");
    }
}
