package com.acme.finance.fpna.planversion.versionthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionScheduleTest {
    @Test
    void startsInNew() {
        PlanVersionSchedule item = PlanVersionSchedules.newPlanVersionSchedule("code-440", "label-111");
        assertEquals(PlanVersionScheduleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        PlanVersionSchedule item = PlanVersionSchedules.newPlanVersionSchedule("code-440", "label-111");
        try {
            item.moveTo(PlanVersionScheduleStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionScheduleStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PlanVersionSchedule item = PlanVersionSchedules.newPlanVersionSchedule("code-440", "label-111");
        item.setStatus(PlanVersionScheduleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionScheduleStatus.NEW), "move");
    }
}
