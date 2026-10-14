package com.acme.finance.investor.distribution.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalDistributionEstimateTest {
    @Test
    void startsInDraft() {
        SeasonalDistributionEstimate item = SeasonalDistributionEstimates.newSeasonalDistributionEstimate("code-494", "title-55");
        assertEquals(SeasonalDistributionEstimateStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        SeasonalDistributionEstimate item = SeasonalDistributionEstimates.newSeasonalDistributionEstimate("code-494", "title-55");
        try {
            item.moveTo(SeasonalDistributionEstimateStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalDistributionEstimateStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SeasonalDistributionEstimate item = SeasonalDistributionEstimates.newSeasonalDistributionEstimate("code-494", "title-55");
        item.setStatus(SeasonalDistributionEstimateStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalDistributionEstimateStatus.DRAFT), "move");
    }
}
