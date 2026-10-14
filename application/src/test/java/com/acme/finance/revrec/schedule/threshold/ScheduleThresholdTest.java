package com.acme.finance.revrec.schedule.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleThresholdTest {
    @Test
    void startsInNew() {
        ScheduleThreshold item = ScheduleThresholds.newScheduleThreshold("code-985", "title-92");
        assertEquals(ScheduleThresholdStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        ScheduleThreshold item = ScheduleThresholds.newScheduleThreshold("code-985", "title-92");
        try {
            item.moveTo(ScheduleThresholdStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduleThresholdStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ScheduleThreshold item = ScheduleThresholds.newScheduleThreshold("code-985", "title-92");
        item.setStatus(ScheduleThresholdStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduleThresholdStatus.NEW), "move");
    }
}
