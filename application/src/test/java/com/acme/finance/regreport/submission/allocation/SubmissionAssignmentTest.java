package com.acme.finance.regreport.submission.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionAssignmentTest {
    @Test
    void startsInIdle() {
        SubmissionAssignment item = SubmissionAssignments.newSubmissionAssignment("code-852", "name-114");
        assertEquals(SubmissionAssignmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        SubmissionAssignment item = SubmissionAssignments.newSubmissionAssignment("code-852", "name-114");
        try {
            item.moveTo(SubmissionAssignmentStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionAssignmentStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        SubmissionAssignment item = SubmissionAssignments.newSubmissionAssignment("code-852", "name-114");
        item.setStatus(SubmissionAssignmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionAssignmentStatus.IDLE), "move");
    }
}
