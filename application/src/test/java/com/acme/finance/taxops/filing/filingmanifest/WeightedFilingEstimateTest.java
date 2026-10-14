package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedFilingEstimateTest {
    @Test
    void startsInDraft() {
        WeightedFilingEstimate item = WeightedFilingEstimates.newWeightedFilingEstimate("code-266", "title-57");
        assertEquals(WeightedFilingEstimateStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        WeightedFilingEstimate item = WeightedFilingEstimates.newWeightedFilingEstimate("code-266", "title-57");
        try {
            item.moveTo(WeightedFilingEstimateStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedFilingEstimateStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WeightedFilingEstimate item = WeightedFilingEstimates.newWeightedFilingEstimate("code-266", "title-57");
        item.setStatus(WeightedFilingEstimateStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedFilingEstimateStatus.DRAFT), "move");
    }
}
