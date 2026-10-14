package com.acme.finance.fpna.scenario.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioScheduleTest {
    @Test
    void startsInProposed() {
        ScenarioSchedule item = ScenarioSchedules.newScenarioSchedule("code-154", "title-128");
        assertEquals(ScenarioScheduleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ScenarioSchedule item = ScenarioSchedules.newScenarioSchedule("code-154", "title-128");
        try {
            item.moveTo(ScenarioScheduleStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioScheduleStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ScenarioSchedule item = ScenarioSchedules.newScenarioSchedule("code-154", "title-128");
        item.setStatus(ScenarioScheduleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioScheduleStatus.PROPOSED), "move");
    }
}
