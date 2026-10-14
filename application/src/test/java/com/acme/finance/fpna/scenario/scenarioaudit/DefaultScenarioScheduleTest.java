package com.acme.finance.fpna.scenario.scenarioaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultScenarioScheduleTest {
    @Test
    void startsInIdle() {
        DefaultScenarioSchedule item = DefaultScenarioSchedules.newDefaultScenarioSchedule("code-688", "name-907");
        assertEquals(DefaultScenarioScheduleStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        DefaultScenarioSchedule item = DefaultScenarioSchedules.newDefaultScenarioSchedule("code-688", "name-907");
        try {
            item.moveTo(DefaultScenarioScheduleStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultScenarioScheduleStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        DefaultScenarioSchedule item = DefaultScenarioSchedules.newDefaultScenarioSchedule("code-688", "name-907");
        item.setStatus(DefaultScenarioScheduleStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultScenarioScheduleStatus.IDLE), "move");
    }
}
