package com.acme.finance.investor.allocation.allocationassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackAllocationAssignmentTest {
    @Test
    void startsInProposed() {
        FallbackAllocationAssignment item = FallbackAllocationAssignments.newFallbackAllocationAssignment("code-397", "title-317");
        assertEquals(FallbackAllocationAssignmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        FallbackAllocationAssignment item = FallbackAllocationAssignments.newFallbackAllocationAssignment("code-397", "title-317");
        try {
            item.moveTo(FallbackAllocationAssignmentStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackAllocationAssignmentStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FallbackAllocationAssignment item = FallbackAllocationAssignments.newFallbackAllocationAssignment("code-397", "title-317");
        item.setStatus(FallbackAllocationAssignmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackAllocationAssignmentStatus.PROPOSED), "move");
    }
}
