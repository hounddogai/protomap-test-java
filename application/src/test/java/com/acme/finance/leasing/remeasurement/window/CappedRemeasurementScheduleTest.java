package com.acme.finance.leasing.remeasurement.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedRemeasurementScheduleTest {
    @Test
    void startsInIdle() {
        CappedRemeasurementSchedule item = CappedRemeasurementSchedules.newCappedRemeasurementSchedule("code-458", "title-890");
        assertEquals(CappedRemeasurementScheduleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        CappedRemeasurementSchedule item = CappedRemeasurementSchedules.newCappedRemeasurementSchedule("code-458", "title-890");
        try {
            item.moveTo(CappedRemeasurementScheduleStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedRemeasurementScheduleStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CappedRemeasurementSchedule item = CappedRemeasurementSchedules.newCappedRemeasurementSchedule("code-458", "title-890");
        item.setStatus(CappedRemeasurementScheduleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedRemeasurementScheduleStatus.IDLE), "move");
    }
}
