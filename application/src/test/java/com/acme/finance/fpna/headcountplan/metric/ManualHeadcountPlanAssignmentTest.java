package com.acme.finance.fpna.headcountplan.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualHeadcountPlanAssignmentTest {
    @Test
    void startsInOpen() {
        ManualHeadcountPlanAssignment item = ManualHeadcountPlanAssignments.newManualHeadcountPlanAssignment("code-273", "label-772");
        assertEquals(ManualHeadcountPlanAssignmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        ManualHeadcountPlanAssignment item = ManualHeadcountPlanAssignments.newManualHeadcountPlanAssignment("code-273", "label-772");
        try {
            item.moveTo(ManualHeadcountPlanAssignmentStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualHeadcountPlanAssignmentStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ManualHeadcountPlanAssignment item = ManualHeadcountPlanAssignments.newManualHeadcountPlanAssignment("code-273", "label-772");
        item.setStatus(ManualHeadcountPlanAssignmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualHeadcountPlanAssignmentStatus.OPEN), "move");
    }
}
