package com.acme.finance.credit.rating.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRatingAssignmentTest {
    @Test
    void startsInPlanned() {
        AdaptiveRatingAssignment item = AdaptiveRatingAssignments.newAdaptiveRatingAssignment("code-750", "label-405");
        assertEquals(AdaptiveRatingAssignmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        AdaptiveRatingAssignment item = AdaptiveRatingAssignments.newAdaptiveRatingAssignment("code-750", "label-405");
        try {
            item.moveTo(AdaptiveRatingAssignmentStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveRatingAssignmentStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        AdaptiveRatingAssignment item = AdaptiveRatingAssignments.newAdaptiveRatingAssignment("code-750", "label-405");
        item.setStatus(AdaptiveRatingAssignmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveRatingAssignmentStatus.PLANNED), "move");
    }
}
