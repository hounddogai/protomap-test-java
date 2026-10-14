package com.acme.finance.regreport.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalFilingEstimateTest {
    @Test
    void startsInPlanned() {
        SeasonalFilingEstimate item = SeasonalFilingEstimates.newSeasonalFilingEstimate("code-797", "title-62");
        assertEquals(SeasonalFilingEstimateStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        SeasonalFilingEstimate item = SeasonalFilingEstimates.newSeasonalFilingEstimate("code-797", "title-62");
        try {
            item.moveTo(SeasonalFilingEstimateStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SeasonalFilingEstimateStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        SeasonalFilingEstimate item = SeasonalFilingEstimates.newSeasonalFilingEstimate("code-797", "title-62");
        item.setStatus(SeasonalFilingEstimateStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SeasonalFilingEstimateStatus.PLANNED), "move");
    }
}
