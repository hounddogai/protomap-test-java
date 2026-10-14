package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedConsolidationEstimateTest {
    @Test
    void startsInOpen() {
        WeightedConsolidationEstimate item = WeightedConsolidationEstimates.newWeightedConsolidationEstimate("code-284", "label-548");
        assertEquals(WeightedConsolidationEstimateStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        WeightedConsolidationEstimate item = WeightedConsolidationEstimates.newWeightedConsolidationEstimate("code-284", "label-548");
        try {
            item.moveTo(WeightedConsolidationEstimateStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedConsolidationEstimateStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        WeightedConsolidationEstimate item = WeightedConsolidationEstimates.newWeightedConsolidationEstimate("code-284", "label-548");
        item.setStatus(WeightedConsolidationEstimateStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedConsolidationEstimateStatus.OPEN), "move");
    }
}
