package com.acme.finance.investor.capitalcall.primarycallestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackCapitalCallAssignmentTest {
    @Test
    void startsInOpen() {
        FallbackCapitalCallAssignment item = FallbackCapitalCallAssignments.newFallbackCapitalCallAssignment("code-632", "title-300");
        assertEquals(FallbackCapitalCallAssignmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        FallbackCapitalCallAssignment item = FallbackCapitalCallAssignments.newFallbackCapitalCallAssignment("code-632", "title-300");
        try {
            item.moveTo(FallbackCapitalCallAssignmentStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackCapitalCallAssignmentStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FallbackCapitalCallAssignment item = FallbackCapitalCallAssignments.newFallbackCapitalCallAssignment("code-632", "title-300");
        item.setStatus(FallbackCapitalCallAssignmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackCapitalCallAssignmentStatus.OPEN), "move");
    }
}
