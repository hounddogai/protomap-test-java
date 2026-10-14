package com.acme.finance.regreport.submission.submissionrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedSubmissionAssignmentTest {
    @Test
    void startsInDraft() {
        WeightedSubmissionAssignment item = WeightedSubmissionAssignments.newWeightedSubmissionAssignment("code-941", "name-104");
        assertEquals(WeightedSubmissionAssignmentStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        WeightedSubmissionAssignment item = WeightedSubmissionAssignments.newWeightedSubmissionAssignment("code-941", "name-104");
        try {
            item.moveTo(WeightedSubmissionAssignmentStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedSubmissionAssignmentStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WeightedSubmissionAssignment item = WeightedSubmissionAssignments.newWeightedSubmissionAssignment("code-941", "name-104");
        item.setStatus(WeightedSubmissionAssignmentStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedSubmissionAssignmentStatus.DRAFT), "move");
    }
}
