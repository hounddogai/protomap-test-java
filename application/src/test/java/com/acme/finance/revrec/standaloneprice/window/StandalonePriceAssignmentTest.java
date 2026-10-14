package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceAssignmentTest {
    @Test
    void startsInPlanned() {
        StandalonePriceAssignment item = StandalonePriceAssignments.newStandalonePriceAssignment("code-716", "label-942");
        assertEquals(StandalonePriceAssignmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        StandalonePriceAssignment item = StandalonePriceAssignments.newStandalonePriceAssignment("code-716", "label-942");
        try {
            item.moveTo(StandalonePriceAssignmentStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceAssignmentStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        StandalonePriceAssignment item = StandalonePriceAssignments.newStandalonePriceAssignment("code-716", "label-942");
        item.setStatus(StandalonePriceAssignmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceAssignmentStatus.PLANNED), "move");
    }
}
