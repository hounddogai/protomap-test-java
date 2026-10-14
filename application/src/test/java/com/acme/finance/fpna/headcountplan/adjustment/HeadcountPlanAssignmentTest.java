package com.acme.finance.fpna.headcountplan.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanAssignmentTest {
    @Test
    void startsInCreated() {
        HeadcountPlanAssignment item = HeadcountPlanAssignments.newHeadcountPlanAssignment("code-683", "name-377");
        assertEquals(HeadcountPlanAssignmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        HeadcountPlanAssignment item = HeadcountPlanAssignments.newHeadcountPlanAssignment("code-683", "name-377");
        try {
            item.moveTo(HeadcountPlanAssignmentStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(HeadcountPlanAssignmentStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        HeadcountPlanAssignment item = HeadcountPlanAssignments.newHeadcountPlanAssignment("code-683", "name-377");
        item.setStatus(HeadcountPlanAssignmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(HeadcountPlanAssignmentStatus.CREATED), "move");
    }
}
