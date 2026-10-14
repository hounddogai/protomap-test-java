package com.acme.finance.taxops.provision.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingProvisionAssignmentTest {
    @Test
    void startsInOpen() {
        RollingProvisionAssignment item = RollingProvisionAssignments.newRollingProvisionAssignment("code-586", "title-189");
        assertEquals(RollingProvisionAssignmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        RollingProvisionAssignment item = RollingProvisionAssignments.newRollingProvisionAssignment("code-586", "title-189");
        try {
            item.moveTo(RollingProvisionAssignmentStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingProvisionAssignmentStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RollingProvisionAssignment item = RollingProvisionAssignments.newRollingProvisionAssignment("code-586", "title-189");
        item.setStatus(RollingProvisionAssignmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingProvisionAssignmentStatus.OPEN), "move");
    }
}
