package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalDistributionForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalDistributionForecastEngine engine = RegionalDistributionForecastEngines.defaultRegionalDistributionForecastEngine();
        RegionalDistributionForecast item = RegionalDistributionForecasts.newRegionalDistributionForecast("code-534", "title-779");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
