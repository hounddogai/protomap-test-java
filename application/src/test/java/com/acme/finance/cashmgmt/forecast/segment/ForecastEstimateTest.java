package com.acme.finance.cashmgmt.forecast.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastEstimateTest {
    @Test
    void startsInCreated() {
        ForecastEstimate item = ForecastEstimates.newForecastEstimate("code-921", "title-534");
        assertEquals(ForecastEstimateStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ForecastEstimate item = ForecastEstimates.newForecastEstimate("code-921", "title-534");
        try {
            item.moveTo(ForecastEstimateStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastEstimateStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ForecastEstimate item = ForecastEstimates.newForecastEstimate("code-921", "title-534");
        item.setStatus(ForecastEstimateStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastEstimateStatus.CREATED), "move");
    }
}
