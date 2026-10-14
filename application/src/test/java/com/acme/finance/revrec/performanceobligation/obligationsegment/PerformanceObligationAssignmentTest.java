package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationAssignmentTest {
    @Test
    void startsInCreated() {
        PerformanceObligationAssignment item = PerformanceObligationAssignments.newPerformanceObligationAssignment("code-270", "name-773");
        assertEquals(PerformanceObligationAssignmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PerformanceObligationAssignment item = PerformanceObligationAssignments.newPerformanceObligationAssignment("code-270", "name-773");
        try {
            item.moveTo(PerformanceObligationAssignmentStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PerformanceObligationAssignmentStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PerformanceObligationAssignment item = PerformanceObligationAssignments.newPerformanceObligationAssignment("code-270", "name-773");
        item.setStatus(PerformanceObligationAssignmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PerformanceObligationAssignmentStatus.CREATED), "move");
    }
}
