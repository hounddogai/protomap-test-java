package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledDeferralAssignmentTest {
    @Test
    void startsInCreated() {
        ScheduledDeferralAssignment item = ScheduledDeferralAssignments.newScheduledDeferralAssignment("code-736", "title-495");
        assertEquals(ScheduledDeferralAssignmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ScheduledDeferralAssignment item = ScheduledDeferralAssignments.newScheduledDeferralAssignment("code-736", "title-495");
        try {
            item.moveTo(ScheduledDeferralAssignmentStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledDeferralAssignmentStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ScheduledDeferralAssignment item = ScheduledDeferralAssignments.newScheduledDeferralAssignment("code-736", "title-495");
        item.setStatus(ScheduledDeferralAssignmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledDeferralAssignmentStatus.CREATED), "move");
    }
}
