package com.acme.finance.investor.allocation.allocationwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedAllocationEstimateTest {
    @Test
    void startsInDraft() {
        WeightedAllocationEstimate item = WeightedAllocationEstimates.newWeightedAllocationEstimate("code-490", "label-990");
        assertEquals(WeightedAllocationEstimateStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        WeightedAllocationEstimate item = WeightedAllocationEstimates.newWeightedAllocationEstimate("code-490", "label-990");
        try {
            item.moveTo(WeightedAllocationEstimateStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedAllocationEstimateStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WeightedAllocationEstimate item = WeightedAllocationEstimates.newWeightedAllocationEstimate("code-490", "label-990");
        item.setStatus(WeightedAllocationEstimateStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedAllocationEstimateStatus.DRAFT), "move");
    }
}
