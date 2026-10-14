package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastVarianceTest {
    @Test
    void startsInCreated() {
        ForecastVariance item = ForecastVariances.newForecastVariance("code-136", "title-308");
        assertEquals(ForecastVarianceStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ForecastVariance item = ForecastVariances.newForecastVariance("code-136", "title-308");
        try {
            item.moveTo(ForecastVarianceStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastVarianceStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ForecastVariance item = ForecastVariances.newForecastVariance("code-136", "title-308");
        item.setStatus(ForecastVarianceStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastVarianceStatus.CREATED), "move");
    }
}
