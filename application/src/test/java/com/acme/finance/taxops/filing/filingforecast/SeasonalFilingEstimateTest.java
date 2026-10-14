package com.acme.finance.taxops.filing.filingforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalFilingEstimateTest {
    @Test
    void startsInDraft() {
        SeasonalFilingEstimate item = SeasonalFilingEstimates.newSeasonalFilingEstimate("code-636", "title-843");
        assertEquals(SeasonalFilingEstimateStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        SeasonalFilingEstimate item = SeasonalFilingEstimates.newSeasonalFilingEstimate("code-636", "title-843");
        try {
            item.moveTo(SeasonalFilingEstimateStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalFilingEstimateStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SeasonalFilingEstimate item = SeasonalFilingEstimates.newSeasonalFilingEstimate("code-636", "title-843");
        item.setStatus(SeasonalFilingEstimateStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalFilingEstimateStatus.DRAFT), "move");
    }
}
