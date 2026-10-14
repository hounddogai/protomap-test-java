package com.acme.finance.fpna.scenario.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualScenarioScheduleTest {
    @Test
    void startsInPlanned() {
        ManualScenarioSchedule item = ManualScenarioSchedules.newManualScenarioSchedule("code-798", "title-424");
        assertEquals(ManualScenarioScheduleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        ManualScenarioSchedule item = ManualScenarioSchedules.newManualScenarioSchedule("code-798", "title-424");
        try {
            item.moveTo(ManualScenarioScheduleStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualScenarioScheduleStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ManualScenarioSchedule item = ManualScenarioSchedules.newManualScenarioSchedule("code-798", "title-424");
        item.setStatus(ManualScenarioScheduleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualScenarioScheduleStatus.PLANNED), "move");
    }
}
