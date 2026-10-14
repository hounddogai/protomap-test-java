package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionGroupTest {
    @Test
    void startsInOpen() {
        PlanVersionGroup item = PlanVersionGroups.newPlanVersionGroup("code-933", "label-536");
        assertEquals(PlanVersionGroupStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        PlanVersionGroup item = PlanVersionGroups.newPlanVersionGroup("code-933", "label-536");
        try {
            item.moveTo(PlanVersionGroupStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PlanVersionGroupStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PlanVersionGroup item = PlanVersionGroups.newPlanVersionGroup("code-933", "label-536");
        item.setStatus(PlanVersionGroupStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PlanVersionGroupStatus.OPEN), "move");
    }
}
