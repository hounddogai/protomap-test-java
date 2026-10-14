package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionScoreTest {
    @Test
    void startsInOpen() {
        PlanVersionScore item = PlanVersionScores.newPlanVersionScore("code-333", "label-617");
        assertEquals(PlanVersionScoreStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        PlanVersionScore item = PlanVersionScores.newPlanVersionScore("code-333", "label-617");
        try {
            item.moveTo(PlanVersionScoreStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionScoreStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PlanVersionScore item = PlanVersionScores.newPlanVersionScore("code-333", "label-617");
        item.setStatus(PlanVersionScoreStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionScoreStatus.OPEN), "move");
    }
}
