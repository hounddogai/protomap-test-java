package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastScheduleTest {
    @Test
    void startsInOpen() {
        ForecastSchedule item = ForecastSchedules.newForecastSchedule("code-169", "name-302");
        assertEquals(ForecastScheduleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        ForecastSchedule item = ForecastSchedules.newForecastSchedule("code-169", "name-302");
        try {
            item.moveTo(ForecastScheduleStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastScheduleStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ForecastSchedule item = ForecastSchedules.newForecastSchedule("code-169", "name-302");
        item.setStatus(ForecastScheduleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastScheduleStatus.OPEN), "move");
    }
}
