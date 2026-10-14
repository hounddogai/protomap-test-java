package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantAssignmentTest {
    @Test
    void startsInOpen() {
        CovenantAssignment item = CovenantAssignments.newCovenantAssignment("code-538", "label-636");
        assertEquals(CovenantAssignmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        CovenantAssignment item = CovenantAssignments.newCovenantAssignment("code-538", "label-636");
        try {
            item.moveTo(CovenantAssignmentStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantAssignmentStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CovenantAssignment item = CovenantAssignments.newCovenantAssignment("code-538", "label-636");
        item.setStatus(CovenantAssignmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantAssignmentStatus.OPEN), "move");
    }
}
