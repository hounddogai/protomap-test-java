package com.acme.finance.fpna.scenario.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalScenarioScheduleTest {
    @Test
    void startsInRequested() {
        RegionalScenarioSchedule item = RegionalScenarioSchedules.newRegionalScenarioSchedule("code-96", "label-688");
        assertEquals(RegionalScenarioScheduleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        RegionalScenarioSchedule item = RegionalScenarioSchedules.newRegionalScenarioSchedule("code-96", "label-688");
        try {
            item.moveTo(RegionalScenarioScheduleStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalScenarioScheduleStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RegionalScenarioSchedule item = RegionalScenarioSchedules.newRegionalScenarioSchedule("code-96", "label-688");
        item.setStatus(RegionalScenarioScheduleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalScenarioScheduleStatus.REQUESTED), "move");
    }
}
