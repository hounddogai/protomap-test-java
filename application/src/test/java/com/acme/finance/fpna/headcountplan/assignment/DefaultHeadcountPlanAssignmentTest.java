package com.acme.finance.fpna.headcountplan.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultHeadcountPlanAssignmentTest {
    @Test
    void startsInCreated() {
        DefaultHeadcountPlanAssignment item = DefaultHeadcountPlanAssignments.newDefaultHeadcountPlanAssignment("code-548", "title-932");
        assertEquals(DefaultHeadcountPlanAssignmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        DefaultHeadcountPlanAssignment item = DefaultHeadcountPlanAssignments.newDefaultHeadcountPlanAssignment("code-548", "title-932");
        try {
            item.moveTo(DefaultHeadcountPlanAssignmentStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultHeadcountPlanAssignmentStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DefaultHeadcountPlanAssignment item = DefaultHeadcountPlanAssignments.newDefaultHeadcountPlanAssignment("code-548", "title-932");
        item.setStatus(DefaultHeadcountPlanAssignmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultHeadcountPlanAssignmentStatus.CREATED), "move");
    }
}
