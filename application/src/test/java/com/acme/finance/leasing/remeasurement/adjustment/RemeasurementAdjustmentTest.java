package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementAdjustmentTest {
    @Test
    void startsInPlanned() {
        RemeasurementAdjustment item = RemeasurementAdjustments.newRemeasurementAdjustment("code-706", "label-888");
        assertEquals(RemeasurementAdjustmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        RemeasurementAdjustment item = RemeasurementAdjustments.newRemeasurementAdjustment("code-706", "label-888");
        try {
            item.moveTo(RemeasurementAdjustmentStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementAdjustmentStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        RemeasurementAdjustment item = RemeasurementAdjustments.newRemeasurementAdjustment("code-706", "label-888");
        item.setStatus(RemeasurementAdjustmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementAdjustmentStatus.PLANNED), "move");
    }
}
