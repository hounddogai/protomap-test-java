package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementScheduleTest {
    @Test
    void startsInIdle() {
        RemeasurementSchedule item = RemeasurementSchedules.newRemeasurementSchedule("code-852", "title-599");
        assertEquals(RemeasurementScheduleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReady() {
        RemeasurementSchedule item = RemeasurementSchedules.newRemeasurementSchedule("code-852", "title-599");
        try {
            item.moveTo(RemeasurementScheduleStatus.READY);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementScheduleStatus.READY, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RemeasurementSchedule item = RemeasurementSchedules.newRemeasurementSchedule("code-852", "title-599");
        item.setStatus(RemeasurementScheduleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementScheduleStatus.IDLE), "move");
    }
}
