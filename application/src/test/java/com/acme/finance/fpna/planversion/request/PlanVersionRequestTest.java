package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionRequestTest {
    @Test
    void startsInPlanned() {
        PlanVersionRequest item = PlanVersionRequests.newPlanVersionRequest("code-507", "title-510");
        assertEquals(PlanVersionRequestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        PlanVersionRequest item = PlanVersionRequests.newPlanVersionRequest("code-507", "title-510");
        try {
            item.moveTo(PlanVersionRequestStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionRequestStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PlanVersionRequest item = PlanVersionRequests.newPlanVersionRequest("code-507", "title-510");
        item.setStatus(PlanVersionRequestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionRequestStatus.PLANNED), "move");
    }
}
