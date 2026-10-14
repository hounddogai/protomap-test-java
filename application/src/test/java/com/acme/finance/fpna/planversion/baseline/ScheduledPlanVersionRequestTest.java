package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledPlanVersionRequestTest {
    @Test
    void startsInNew() {
        ScheduledPlanVersionRequest item = ScheduledPlanVersionRequests.newScheduledPlanVersionRequest("code-614", "title-679");
        assertEquals(ScheduledPlanVersionRequestStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        ScheduledPlanVersionRequest item = ScheduledPlanVersionRequests.newScheduledPlanVersionRequest("code-614", "title-679");
        try {
            item.moveTo(ScheduledPlanVersionRequestStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledPlanVersionRequestStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ScheduledPlanVersionRequest item = ScheduledPlanVersionRequests.newScheduledPlanVersionRequest("code-614", "title-679");
        item.setStatus(ScheduledPlanVersionRequestStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledPlanVersionRequestStatus.NEW), "move");
    }
}
