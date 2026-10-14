package com.acme.finance.investor.allocation.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationAssignmentTest {
    @Test
    void startsInOpen() {
        AllocationAssignment item = AllocationAssignments.newAllocationAssignment("code-990", "title-864");
        assertEquals(AllocationAssignmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        AllocationAssignment item = AllocationAssignments.newAllocationAssignment("code-990", "title-864");
        try {
            item.moveTo(AllocationAssignmentStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationAssignmentStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AllocationAssignment item = AllocationAssignments.newAllocationAssignment("code-990", "title-864");
        item.setStatus(AllocationAssignmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationAssignmentStatus.OPEN), "move");
    }
}
