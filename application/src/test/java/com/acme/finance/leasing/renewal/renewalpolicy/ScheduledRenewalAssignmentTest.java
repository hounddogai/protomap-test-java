package com.acme.finance.leasing.renewal.renewalpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledRenewalAssignmentTest {
    @Test
    void startsInProposed() {
        ScheduledRenewalAssignment item = ScheduledRenewalAssignments.newScheduledRenewalAssignment("code-419", "name-544");
        assertEquals(ScheduledRenewalAssignmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ScheduledRenewalAssignment item = ScheduledRenewalAssignments.newScheduledRenewalAssignment("code-419", "name-544");
        try {
            item.moveTo(ScheduledRenewalAssignmentStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledRenewalAssignmentStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ScheduledRenewalAssignment item = ScheduledRenewalAssignments.newScheduledRenewalAssignment("code-419", "name-544");
        item.setStatus(ScheduledRenewalAssignmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledRenewalAssignmentStatus.PROPOSED), "move");
    }
}
