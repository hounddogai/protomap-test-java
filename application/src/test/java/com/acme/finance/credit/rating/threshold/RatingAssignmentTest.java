package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingAssignmentTest {
    @Test
    void startsInIdle() {
        RatingAssignment item = RatingAssignments.newRatingAssignment("code-409", "title-628");
        assertEquals(RatingAssignmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToStopped() {
        RatingAssignment item = RatingAssignments.newRatingAssignment("code-409", "title-628");
        try {
            item.moveTo(RatingAssignmentStatus.STOPPED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RatingAssignmentStatus.STOPPED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RatingAssignment item = RatingAssignments.newRatingAssignment("code-409", "title-628");
        item.setStatus(RatingAssignmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RatingAssignmentStatus.IDLE), "move");
    }
}
