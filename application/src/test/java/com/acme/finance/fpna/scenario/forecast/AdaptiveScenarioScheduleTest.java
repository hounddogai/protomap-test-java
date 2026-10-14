package com.acme.finance.fpna.scenario.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveScenarioScheduleTest {
    @Test
    void startsInPlanned() {
        AdaptiveScenarioSchedule item = AdaptiveScenarioSchedules.newAdaptiveScenarioSchedule("code-652", "name-855");
        assertEquals(AdaptiveScenarioScheduleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        AdaptiveScenarioSchedule item = AdaptiveScenarioSchedules.newAdaptiveScenarioSchedule("code-652", "name-855");
        try {
            item.moveTo(AdaptiveScenarioScheduleStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveScenarioScheduleStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AdaptiveScenarioSchedule item = AdaptiveScenarioSchedules.newAdaptiveScenarioSchedule("code-652", "name-855");
        item.setStatus(AdaptiveScenarioScheduleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveScenarioScheduleStatus.PLANNED), "move");
    }
}
