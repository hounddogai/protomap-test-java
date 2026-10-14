package com.acme.finance.credit.covenant.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCovenantAssignmentTest {
    @Test
    void startsInNew() {
        FallbackCovenantAssignment item = FallbackCovenantAssignments.newFallbackCovenantAssignment("code-831", "label-84");
        assertEquals(FallbackCovenantAssignmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        FallbackCovenantAssignment item = FallbackCovenantAssignments.newFallbackCovenantAssignment("code-831", "label-84");
        try {
            item.moveTo(FallbackCovenantAssignmentStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackCovenantAssignmentStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FallbackCovenantAssignment item = FallbackCovenantAssignments.newFallbackCovenantAssignment("code-831", "label-84");
        item.setStatus(FallbackCovenantAssignmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackCovenantAssignmentStatus.NEW), "move");
    }
}
