package com.acme.finance.taxops.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingEstimateTest {
    @Test
    void startsInPlanned() {
        FilingEstimate item = FilingEstimates.newFilingEstimate("code-622", "name-699");
        assertEquals(FilingEstimateStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        FilingEstimate item = FilingEstimates.newFilingEstimate("code-622", "name-699");
        try {
            item.moveTo(FilingEstimateStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingEstimateStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        FilingEstimate item = FilingEstimates.newFilingEstimate("code-622", "name-699");
        item.setStatus(FilingEstimateStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingEstimateStatus.PLANNED), "move");
    }
}
