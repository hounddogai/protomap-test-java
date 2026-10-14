package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingAssignmentTest {
    @Test
    void startsInProposed() {
        FilingAssignment item = FilingAssignments.newFilingAssignment("code-400", "title-249");
        assertEquals(FilingAssignmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FilingAssignment item = FilingAssignments.newFilingAssignment("code-400", "title-249");
        try {
            item.moveTo(FilingAssignmentStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingAssignmentStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FilingAssignment item = FilingAssignments.newFilingAssignment("code-400", "title-249");
        item.setStatus(FilingAssignmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingAssignmentStatus.PROPOSED), "move");
    }
}
