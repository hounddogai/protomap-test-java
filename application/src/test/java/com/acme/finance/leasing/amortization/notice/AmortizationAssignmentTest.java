package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationAssignmentTest {
    @Test
    void startsInOpen() {
        AmortizationAssignment item = AmortizationAssignments.newAmortizationAssignment("code-828", "label-851");
        assertEquals(AmortizationAssignmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        AmortizationAssignment item = AmortizationAssignments.newAmortizationAssignment("code-828", "label-851");
        try {
            item.moveTo(AmortizationAssignmentStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationAssignmentStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AmortizationAssignment item = AmortizationAssignments.newAmortizationAssignment("code-828", "label-851");
        item.setStatus(AmortizationAssignmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationAssignmentStatus.OPEN), "move");
    }
}
