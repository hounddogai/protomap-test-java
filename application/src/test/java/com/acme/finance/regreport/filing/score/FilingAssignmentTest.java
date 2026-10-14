package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingAssignmentTest {
    @Test
    void startsInPlanned() {
        FilingAssignment item = FilingAssignments.newFilingAssignment("code-181", "label-911");
        assertEquals(FilingAssignmentStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCancelled() {
        FilingAssignment item = FilingAssignments.newFilingAssignment("code-181", "label-911");
        try {
            item.moveTo(FilingAssignmentStatus.CANCELLED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingAssignmentStatus.CANCELLED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FilingAssignment item = FilingAssignments.newFilingAssignment("code-181", "label-911");
        item.setStatus(FilingAssignmentStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingAssignmentStatus.PLANNED), "move");
    }
}
