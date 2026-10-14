package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationAssignmentTest {
    @Test
    void startsInProposed() {
        EliminationAssignment item = EliminationAssignments.newEliminationAssignment("code-870", "title-472");
        assertEquals(EliminationAssignmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        EliminationAssignment item = EliminationAssignments.newEliminationAssignment("code-870", "title-472");
        try {
            item.moveTo(EliminationAssignmentStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationAssignmentStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        EliminationAssignment item = EliminationAssignments.newEliminationAssignment("code-870", "title-472");
        item.setStatus(EliminationAssignmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationAssignmentStatus.PROPOSED), "move");
    }
}
