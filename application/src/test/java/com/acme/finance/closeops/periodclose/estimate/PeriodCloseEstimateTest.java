package com.acme.finance.closeops.periodclose.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseEstimateTest {
    @Test
    void startsInOpen() {
        PeriodCloseEstimate item = PeriodCloseEstimates.newPeriodCloseEstimate("code-239", "title-32");
        assertEquals(PeriodCloseEstimateStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        PeriodCloseEstimate item = PeriodCloseEstimates.newPeriodCloseEstimate("code-239", "title-32");
        try {
            item.moveTo(PeriodCloseEstimateStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseEstimateStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        PeriodCloseEstimate item = PeriodCloseEstimates.newPeriodCloseEstimate("code-239", "title-32");
        item.setStatus(PeriodCloseEstimateStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseEstimateStatus.OPEN), "move");
    }
}
