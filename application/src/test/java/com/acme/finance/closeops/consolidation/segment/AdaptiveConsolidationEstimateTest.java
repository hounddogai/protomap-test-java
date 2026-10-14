package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveConsolidationEstimateTest {
    @Test
    void startsInDraft() {
        AdaptiveConsolidationEstimate item = AdaptiveConsolidationEstimates.newAdaptiveConsolidationEstimate("code-561", "title-303");
        assertEquals(AdaptiveConsolidationEstimateStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        AdaptiveConsolidationEstimate item = AdaptiveConsolidationEstimates.newAdaptiveConsolidationEstimate("code-561", "title-303");
        try {
            item.moveTo(AdaptiveConsolidationEstimateStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveConsolidationEstimateStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        AdaptiveConsolidationEstimate item = AdaptiveConsolidationEstimates.newAdaptiveConsolidationEstimate("code-561", "title-303");
        item.setStatus(AdaptiveConsolidationEstimateStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveConsolidationEstimateStatus.DRAFT), "move");
    }
}
