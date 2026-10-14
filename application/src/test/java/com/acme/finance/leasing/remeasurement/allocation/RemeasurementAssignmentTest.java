package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementAssignmentTest {
    @Test
    void startsInProposed() {
        RemeasurementAssignment item = RemeasurementAssignments.newRemeasurementAssignment("code-805", "name-851");
        assertEquals(RemeasurementAssignmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        RemeasurementAssignment item = RemeasurementAssignments.newRemeasurementAssignment("code-805", "name-851");
        try {
            item.moveTo(RemeasurementAssignmentStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementAssignmentStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        RemeasurementAssignment item = RemeasurementAssignments.newRemeasurementAssignment("code-805", "name-851");
        item.setStatus(RemeasurementAssignmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementAssignmentStatus.PROPOSED), "move");
    }
}
