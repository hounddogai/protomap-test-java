package com.acme.finance.leasing.paymentschedule.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPaymentScheduleCheckpointTest {
    @Test
    void startsInNew() {
        WeightedPaymentScheduleCheckpoint item = WeightedPaymentScheduleCheckpoints.newWeightedPaymentScheduleCheckpoint("code-312", "label-789");
        assertEquals(WeightedPaymentScheduleCheckpointStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        WeightedPaymentScheduleCheckpoint item = WeightedPaymentScheduleCheckpoints.newWeightedPaymentScheduleCheckpoint("code-312", "label-789");
        try {
            item.moveTo(WeightedPaymentScheduleCheckpointStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedPaymentScheduleCheckpointStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        WeightedPaymentScheduleCheckpoint item = WeightedPaymentScheduleCheckpoints.newWeightedPaymentScheduleCheckpoint("code-312", "label-789");
        item.setStatus(WeightedPaymentScheduleCheckpointStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedPaymentScheduleCheckpointStatus.NEW), "move");
    }
}
