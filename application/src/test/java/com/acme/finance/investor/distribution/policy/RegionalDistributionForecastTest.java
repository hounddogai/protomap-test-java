package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalDistributionForecastTest {
    @Test
    void startsInNew() {
        RegionalDistributionForecast item = RegionalDistributionForecasts.newRegionalDistributionForecast("code-534", "title-779");
        assertEquals(RegionalDistributionForecastStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        RegionalDistributionForecast item = RegionalDistributionForecasts.newRegionalDistributionForecast("code-534", "title-779");
        try {
            item.moveTo(RegionalDistributionForecastStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalDistributionForecastStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RegionalDistributionForecast item = RegionalDistributionForecasts.newRegionalDistributionForecast("code-534", "title-779");
        item.setStatus(RegionalDistributionForecastStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalDistributionForecastStatus.NEW), "move");
    }
}
